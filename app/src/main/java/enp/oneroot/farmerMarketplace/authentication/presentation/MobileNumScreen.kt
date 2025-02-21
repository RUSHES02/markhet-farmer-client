package enp.oneroot.farmerMarketplace.authentication.presentation

import android.app.Activity
import android.app.PendingIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest
import com.google.android.gms.auth.api.identity.Identity
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.authentication.presentation.state.SendOtpState
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomButton
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomTextField
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary4
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import kotlinx.coroutines.delay
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun MobileNumScreen(
	onSendOtp: (String) -> Unit,
	onSuccess: () -> Unit,
	sendOtpState: SendOtpState
) {
	val mixPanel: MixpanelAPI = koinInject()
	val context = LocalContext.current
	val transitionState = remember { MutableTransitionState(false) }
	val imeInsets = WindowInsets.ime
	val dialogPadding = imeInsets.asPaddingValues()
	LaunchedEffect(Unit) {
		delay(8000)
		transitionState.targetState = true
	}
	
	Scaffold {innerPadding ->
		Box(
			modifier = Modifier
				.fillMaxSize()
				.background(Color.Transparent)
		) {
			AuthBgScreen()
			
			Box (
				modifier = Modifier
					.padding(16.dp)
					.align(Alignment.BottomCenter)
					.padding(innerPadding)
			) {
				AnimatedVisibility(
					modifier = Modifier,
					visible = transitionState.targetState,
					enter = fadeIn(
						animationSpec = tween(
							durationMillis = 3000,
							easing = LinearOutSlowInEasing
						)
					) +
						slideInVertically(
							initialOffsetY = { it },
							animationSpec = tween(
								durationMillis = 3000,
								easing = LinearOutSlowInEasing
							)
						),
					exit = fadeOut(animationSpec = tween(1000)) +
						slideOutVertically(
							targetOffsetY = { it },
							animationSpec = tween(durationMillis = 1000)
						)
				) {
					Box(
						modifier = Modifier
							.fillMaxWidth()
							.align(Alignment.BottomCenter)
							.windowInsetsPadding(WindowInsets.ime)
							.background(
								color = surfaceColor,
								shape = RoundedCornerShape(40f)
							)
					) {
						var mobileNumber by remember { mutableStateOf("") }
						val focusRequester = remember { FocusRequester() }
						
						val phoneNumberHintIntentResultLauncher =
							rememberLauncherForActivityResult(
								contract = ActivityResultContracts.StartIntentSenderForResult()
							) { result ->
								try {
									val phoneNumberHint = Identity
										.getSignInClient(context as Activity)
										.getPhoneNumberFromIntent(result.data)
									mobileNumber = phoneNumberHint.substring(3).takeLast(10)
									mixPanel.track("MobilePopulate", JSONObject().apply {
										put("success", false)
									})
								} catch (e: Exception) {
								}
							}
						
						val getPhoneNumberHint = {
							val request: GetPhoneNumberHintIntentRequest =
								GetPhoneNumberHintIntentRequest.builder().build()
							try {
								Identity.getSignInClient(context as Activity)
									.getPhoneNumberHintIntent(request)
									.addOnSuccessListener { result: PendingIntent ->
										try {
											phoneNumberHintIntentResultLauncher.launch(
												IntentSenderRequest.Builder(result).build()
											)
										} catch (e: Exception) {
										}
									}
									.addOnFailureListener {
									}
							} catch (e: Exception) {
							}
						}
						
						LaunchedEffect(sendOtpState) {
							if (sendOtpState.success) {
								onSuccess()
							}
						}
						
						LaunchedEffect(Unit) {
							focusRequester.requestFocus()
							getPhoneNumberHint()
						}
						var errorNum by remember {
							mutableStateOf("")
						}
						Column(
							modifier = Modifier
								.fillMaxWidth()
								.padding(16.dp),
							verticalArrangement = Arrangement.spacedBy(16.dp),
							horizontalAlignment = Alignment.CenterHorizontally
						) {
							Row(
								modifier = Modifier
									.fillMaxWidth()
							) {
								IconButton(
									modifier = Modifier,
									
									onClick = {
									
									}
								) {
									Icon(
										imageVector = ImageVector.vectorResource(R.drawable.ic_back),
										contentDescription = "Back",
										tint = greyPrimary1
									)
								}
							}
							
							Column(
								verticalArrangement = Arrangement.spacedBy(
									8.dp,
									Alignment.CenterVertically
								),
							) {
								Text(
									modifier = Modifier
										.fillMaxWidth(),
									text = stringResource(R.string.mobile_heading),
									style = MaterialTheme.typography.headlineMedium,
									color = greyPrimary1,
									textAlign = TextAlign.Center
								)
								
								Text(
									modifier = Modifier
										.fillMaxWidth(),
									text = stringResource(R.string.mobile_subheading),
									color = greySecondary4,
									style = MaterialTheme.typography.headlineSmall,
									textAlign = TextAlign.Center
								)
							}
							
							CustomTextField(
								modifier = Modifier
									.fillMaxWidth()
									.focusRequester(focusRequester),
								label = stringResource(R.string.mobile_label),
								placeholder = stringResource(R.string.mobile_ph),
								description = stringResource(R.string.mobile_des),
								value = mobileNumber,
								error = errorNum,
								onValueChange = {
									if (it.length <= 10)
										mobileNumber = it
								},
								keyboardOptions = KeyboardOptions.Default.copy(
									keyboardType = KeyboardType.Number
								),
							)
							
							val annotatedString = buildAnnotatedString {
								withLink(
									LinkAnnotation.Url(url = "https://play.google.com/store/apps/details?id=enp.oneroot.marketplace")
								) {
									withStyle(
										style = SpanStyle(
											color = greySecondary1,
										)
									) {
										append(context.getString(R.string.change_to_buyer))
									}
									withStyle(
										style = SpanStyle(
											color = secondaryColor1,
										)
									) {
										append(context.getString(R.string.click_here))
									}
								}
							}
							Row(
								horizontalArrangement = Arrangement.spacedBy(4.dp)
							) {
								Text(
									text = annotatedString,
									style = MaterialTheme.typography.bodyMedium,
								)
							}
							
							CustomButton(
								modifier = Modifier
									.fillMaxWidth(),
								text = stringResource(R.string.submit),
								onClick = {
									if (mobileNumber.length < 10) errorNum =
										context.getString(R.string.error_num)
									else {
										onSendOtp(mobileNumber)
										mobileNumber = ""
									}
								}
							)
						}
					}
				}
			}
		}
	}
}

@Preview
@Composable
private fun MobileNumScreenPreview() {
	MobileNumScreen(
		onSendOtp = { },
		onSuccess = { },
		sendOtpState =  SendOtpState()
	)
}