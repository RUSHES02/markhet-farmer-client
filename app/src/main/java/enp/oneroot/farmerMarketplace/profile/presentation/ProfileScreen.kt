package enp.oneroot.farmerMarketplace.profile.presentation

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.BuildConfig
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomAppBar
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper
import enp.oneroot.farmerMarketplace.profile.presentation.components.LanguageChangeDialog
import enp.oneroot.farmerMarketplace.profile.presentation.components.LogOutDialog
import enp.oneroot.farmerMarketplace.profile.presentation.components.ProfileOptions
import enp.oneroot.farmerMarketplace.profile.presentation.state.UpdateDetailState
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary2
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary4
import enp.oneroot.farmerMarketplace.ui.theme.neutral1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
	updateLanguage: (String) -> Unit = {},
	languageState: UpdateDetailState,
	farmerDetails: Farmer?,
	logout: () -> Unit,
	getBuyerDetails: () -> Unit,
	toBookings: () -> Unit,
	manageCrops: () -> Unit
) {
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	LaunchedEffect(Unit) {
		getBuyerDetails()
		mixPanel.track("ProfilePage")
		cleverTap.pushEvent("ProfilePage", mapOf(
			"Identity" to "FARMER",
		))
	}
	LaunchedEffect(Unit) {
		getBuyerDetails()
	}
	
	var languageEditDialog by remember {
		mutableStateOf(false)
	}
	if (languageEditDialog){
		LanguageChangeDialog(
			onDismiss = {
				languageEditDialog = false
			},
			updateLanguage = { language ->
				updateLanguage(language)
			},
			languageState = languageState
		)
	}
	
	var logOutDialog by remember {
		mutableStateOf(false)
	}
	if (logOutDialog){
		LogOutDialog(
			onDismiss = {
				logOutDialog = false
			},
			logout = {
				logout()
				restartActivity(context)
			}
		)
	}
	
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.profile)
			)
		}
	) { innerPadding ->
		Column(
			modifier = Modifier
				.fillMaxSize()
				.background(surfaceColor)
				.padding(innerPadding)
				.padding(16.dp)
				.verticalScroll(rememberScrollState()),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(16.dp)
		) {
			Column(
				modifier = Modifier
					.fillMaxWidth(),
				horizontalAlignment = Alignment.CenterHorizontally,
				verticalArrangement = Arrangement.spacedBy(4.dp)
			) {
				Image(
					modifier = Modifier
						.size(80.dp)
						.clip(RoundedCornerShape(20f))
						.background(neutral1)
						.fillMaxSize(),
					painter = painterResource(R.drawable.img_user),
					contentDescription = "",
					contentScale = ContentScale.Crop
				)
				
				Text(
					text = farmerDetails?.name ?: "",
					style = MaterialTheme.typography.labelLarge,
					color = greyPrimary3
				)
				
				Text(
					text = farmerDetails?.mobileNumber ?: "",
					style = MaterialTheme.typography.bodyMedium,
					color = greySecondary2
				)
				
				if (farmerDetails?.isVerified == true) {
					Row(
						modifier = Modifier
							.height(IntrinsicSize.Min),
						verticalAlignment = Alignment.CenterVertically,
						horizontalArrangement = Arrangement.spacedBy(2.dp)
					) {
						Text(
							text = stringResource(R.string.verified),
							style = MaterialTheme.typography.titleSmall,
							color = greySecondary4
						)
						
						Icon(
							modifier = Modifier
								.size(20.dp),
							imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
							contentDescription = "Verified",
							tint = secondaryColor1
						)
					}
				}
				
				Row(
					modifier = Modifier
						.height(IntrinsicSize.Min)
						.fillMaxWidth(),
					verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally)
				) {
					Text(
						text = farmerDetails?.village ?: "",
						style = MaterialTheme.typography.bodyMedium,
						color = greySecondary2
					)
					VerticalDivider(
						thickness = 2.dp,
						color = greySecondary2,
					)
					Text(
						text = farmerDetails?.taluk ?: "",
						style = MaterialTheme.typography.bodyMedium,
						color = greySecondary2
					)
					VerticalDivider(
						thickness = 2.dp,
						color = greySecondary2,
					)
					Text(
						text = farmerDetails?.district ?: "",
						style = MaterialTheme.typography.bodyMedium,
						color = greySecondary2
					)
				}
			}
			
			Column(
				verticalArrangement = Arrangement.spacedBy(4.dp)
			){
				ProfileOptions(
					name = stringResource(R.string.change_language),
					onClick = {
						languageEditDialog = true
					}
				)
				ProfileOptions(
					name = stringResource(R.string.your_crops),
					onClick = {
						manageCrops()
					}
				)
				ProfileOptions(
					name = stringResource(R.string.your_bookings),
					onClick = {
						toBookings()
					}
				)
				ProfileOptions(
					name = stringResource(R.string.logout),
					onClick = {
						logOutDialog = true
					}
				)
			}
			
			Spacer(modifier = Modifier.weight(1f))
			
			Row(
				modifier = Modifier
					.clickable{
						val dialIntent = Intent(Intent.ACTION_DIAL).apply {
							data = Uri.parse("tel:${BuildConfig.CUS_SER}")
						}
						context.startActivity(dialIntent)
						mixPanel.track("CustomerService", JSONObject().apply {
							put("source", "Profile")
						})
						cleverTap.pushEvent("CustomerService", mapOf(
							"Identity" to "FARMER",
							"source" to "Profile"
						))
					},
				horizontalArrangement = Arrangement.spacedBy(4.dp)
			) {
				Text(
					text = stringResource(R.string.need_help),
					style = MaterialTheme.typography.bodyMedium,
					color = greySecondary1
				)
				Text(
					text = stringResource(R.string.call_us),
					style = MaterialTheme.typography.bodyMedium,
					fontWeight = FontWeight.SemiBold,
					color = secondaryColor1
				)
			}
		}
	}
}

fun restartActivity(context: Context) {
	val activity = context as? Activity
	val intent = activity?.intent
	activity?.finish()
//	activity?.startActivity(intent)
}

@Preview
@Composable
private fun ProfileScreenPreview() {
	ProfileScreen(
		updateLanguage = { },
		languageState = UpdateDetailState(),
		farmerDetails = Farmer(
			name = "Abhijaan",
			isVerified = true
		),
		logout = {},
		getBuyerDetails = {},
		toBookings = {},
		manageCrops = {}
	)
}


//				Row(
//					modifier = Modifier
//						.height(IntrinsicSize.Min)
//						.fillMaxWidth(),
//					verticalAlignment = Alignment.CenterVertically,
//					horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally)
//				) {
//					farmerDetails?.crops?.forEachIndexed { i, cropType ->
//						Text(
//							text = CropHelper.getCropName(cropType, lngTag),
//							style = MaterialTheme.typography.bodyMedium,
//							color = greySecondary2
//						)
//						if (i != farmerDetails.crops.lastIndex) {
//							VerticalDivider(
//								thickness = 2.dp,
//								color = greySecondary2,
//							)
//						}
//					}
//				}
