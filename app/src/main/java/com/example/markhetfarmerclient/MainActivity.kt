package com.example.markhetfarmerclient

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.example.markhetfarmerclient.authentication.presentation.utils.AppSignatureHashHelper
import com.example.markhetfarmerclient.core.data.local.TokenManager
import com.example.markhetfarmerclient.core.domain.CoreRepository
import com.example.markhetfarmerclient.core.presentation.navigation.RootNavigationGraph
import com.example.markhetfarmerclient.ui.theme.MarkhetFarmerClientTheme
import kotlinx.coroutines.launch
import org.koin.compose.koinInject

class MainActivity : ComponentActivity() {
	@RequiresApi(Build.VERSION_CODES.TIRAMISU)
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		val TAG = "MainActivity"
		enableEdgeToEdge()
		WindowCompat.setDecorFitsSystemWindows(window, false)
		AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
		setContent {
			var tokenManager: TokenManager = koinInject()
			var coreRepository: CoreRepository = koinInject()
			var fetchedFcmToken by remember {
				mutableStateOf("")
			}
			
			val list = AppSignatureHashHelper(this).appSignatures
			Log.d(TAG, "onCreate: $list")
			
			LaunchedEffect(fetchedFcmToken) {
				if (tokenManager.getFcmToken() != fetchedFcmToken){
					lifecycleScope.launch{
						coreRepository.updateFcmToken(
							fcmToken = fetchedFcmToken.toString(),
							userId = ""
						)
						
						tokenManager.saveFcmToken(fetchedFcmToken.toString())
					}
				}
			}
			
			MarkhetFarmerClientTheme {
				Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
					RootNavigationGraph(
						navController = rememberNavController(),
						modifier = Modifier
							.padding(innerPadding)
					)
				}
			}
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