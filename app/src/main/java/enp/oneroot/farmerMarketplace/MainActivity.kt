package enp.oneroot.farmerMarketplace

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentSender
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.clevertap.android.sdk.CleverTapAPI
import com.google.android.play.core.appupdate.AppUpdateInfo
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.appupdate.AppUpdateOptions
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability
import com.google.android.play.core.ktx.isFlexibleUpdateAllowed
import com.google.android.play.core.ktx.isImmediateUpdateAllowed
import enp.oneroot.farmerMarketplace.authentication.presentation.utils.AppSignatureHashHelper
import enp.oneroot.farmerMarketplace.core.data.fcm.createConversationNotificationChannel
import enp.oneroot.farmerMarketplace.core.data.fcm.createDefaultNotificationChannel
import enp.oneroot.farmerMarketplace.core.data.fcm.createEngageNotificationChannel
import enp.oneroot.farmerMarketplace.core.data.fcm.createHarvestNotificationChannel
import enp.oneroot.farmerMarketplace.core.data.fcm.createMarketPriceNotificationChannel
import enp.oneroot.farmerMarketplace.core.data.fcm.createSurveysNotificationChannel
import enp.oneroot.farmerMarketplace.core.data.fcm.createUpdatesNotificationChannel
import enp.oneroot.farmerMarketplace.core.data.local.TokenManager
import enp.oneroot.farmerMarketplace.core.domain.CoreRepository
import enp.oneroot.farmerMarketplace.core.presentation.navigation.RootNavigationGraph
import enp.oneroot.farmerMarketplace.core.presentation.utils.ChatHelper
import enp.oneroot.farmerMarketplace.ui.theme.MarkhetFarmerClientTheme
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import kotlinx.coroutines.launch
import org.koin.compose.koinInject

class MainActivity : AppCompatActivity() {
	private lateinit var tokenReceiver: BroadcastReceiver
	private lateinit var appUpdateManager: AppUpdateManager
	private val updateType = AppUpdateType.IMMEDIATE
	private lateinit var navController: NavHostController
	
	@RequiresApi(Build.VERSION_CODES.TIRAMISU)
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		val TAG = "MainActivity"
		enableEdgeToEdge()

		createDefaultNotificationChannel()
		createHarvestNotificationChannel()
		createMarketPriceNotificationChannel()
		createEngageNotificationChannel()
		createConversationNotificationChannel()
		createSurveysNotificationChannel()
		createUpdatesNotificationChannel()

		appUpdateManager = AppUpdateManagerFactory.create(applicationContext)
		checkForUpdates()
		WindowCompat.setDecorFitsSystemWindows(window, false)
		AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
		setContent {
			var tokenManager: TokenManager = koinInject()
			var coreRepository: CoreRepository = koinInject()
			var fetchedFcmToken by remember {
				mutableStateOf("")
			}
			val cleverTap: CleverTapAPI = koinInject()
			
			val list = AppSignatureHashHelper(this).appSignatures
			Log.d(TAG, "onCreate: $list")
			Log.d("MainActivity", "DeviceId: ${ChatHelper.getAndroidId(this)}")
			Log.d("MainActivity", "FCM Token: ${tokenManager.getFcmToken()}")
			
			LaunchedEffect(fetchedFcmToken) {
				if (fetchedFcmToken.isNotEmpty()) {
					if (tokenManager.getFcmToken() != fetchedFcmToken) {
						lifecycleScope.launch {
							coreRepository.updateFcmToken(
								fcmToken = fetchedFcmToken.toString(),
								userId = ""
							)
							tokenManager.saveFcmToken(fetchedFcmToken.toString())
							cleverTap.pushFcmRegistrationId(fetchedFcmToken.toString(), true)
						}
					}
				}
			}
			tokenReceiver = object : BroadcastReceiver() {
				override fun onReceive(context: Context, intent: Intent) {
					if (intent.action == "NEW_TOKEN_ACTION") {
						val token = intent.getStringExtra("token")
						fetchedFcmToken = token.toString()
					}
				}
			}
			MarkhetFarmerClientTheme {
				Scaffold(
					modifier = Modifier.fillMaxSize()
				) { innerPadding ->
					navController = rememberNavController()
					
					LaunchedEffect(Unit) {
						val intentData = intent?.data?.toString()
						Log.d("DeepLink", "Intent Data: $intentData")
						
						intentData?.let { deepLink ->
							val extractedId = deepLink.substringAfterLast("/")  // Extracts crop_id
							Log.d("DeepLink", "Extracted ID: $extractedId")
							
							if (extractedId.isNotEmpty()) {
								Log.d("DeepLink", "DeepLinking: $extractedId")
							}
						}
					}
					Box {
						RootNavigationGraph(
							navController = navController,
							modifier = Modifier
						)
						0
						if (BuildConfig.IS_DEBUG_BUILD) {
							Box(
								modifier = Modifier
									.size(40.dp)
									.clip(CircleShape)
									.background(dangerColor)
									.align(Alignment.Center),
							) {
								Text(
									modifier = Modifier
										.align(Alignment.Center),
									text = "Plivo",
									style = MaterialTheme.typography.labelMedium,
									color = surfaceColor
								)
							}
							Log.d("Debug", "onCreate: true")
						}
					}
				}
			}
		}
	}
	override fun onResume() {
		super.onResume()
		// Check if there's an update in progress and resume it
		appUpdateManager.appUpdateInfo.addOnSuccessListener { info ->
			if (info.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS) {
				startUpdateFlow(info)
			}
		}
	}
	
	private fun checkForUpdates() {
		appUpdateManager.appUpdateInfo.addOnSuccessListener {info ->
			val isUpdateAvailable = info.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
			val isUpdateAllowed = when(updateType){
				AppUpdateType.IMMEDIATE -> info.isImmediateUpdateAllowed
				AppUpdateType.FLEXIBLE -> info.isFlexibleUpdateAllowed
				else -> false
			}
			if (isUpdateAllowed && isUpdateAvailable) {
				startUpdateFlow(info)
			} else if (isUpdateAvailable) {
				forceCloseApp()
			}
		}
	}
	
	private fun startUpdateFlow(info: AppUpdateInfo) {
		val appUpdateOptions = when (updateType) {
			AppUpdateType.IMMEDIATE -> AppUpdateOptions.newBuilder(AppUpdateType.IMMEDIATE).build()
			AppUpdateType.FLEXIBLE -> AppUpdateOptions.newBuilder(AppUpdateType.FLEXIBLE).build()
			else -> throw IllegalArgumentException("Invalid update type")
		}
		
		try {
			appUpdateManager.startUpdateFlowForResult(
				info,
				this,
				appUpdateOptions,
				123
			)
		} catch (e: IntentSender.SendIntentException) {
			Log.e("MainActivity", "Failed to start update flow", e)
			forceCloseApp()
		}
	}
	
	private fun forceCloseApp() {
		Toast.makeText(this, "This update is required!", Toast.LENGTH_LONG).show()
		finishAffinity()
	}
	
	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
		super.onActivityResult(requestCode, resultCode, data)
		if (resultCode == 123){
			if (resultCode != RESULT_OK){
				forceCloseApp()
			}
		}
	}
	
	override fun onNewIntent(intent: Intent) {
		super.onNewIntent(intent)
		setIntent(intent)
		handleIntent(intent)
	}
	
	private fun handleIntent(intent: Intent?) {
		val intentData = intent?.data?.toString()
		intentData?.let { deepLink ->
			navController.handleDeepLink(intent)
		}
	}
}

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
	MarkhetFarmerClientTheme {
		RootNavigationGraph(
			navController = rememberNavController(),
		)
	}
}