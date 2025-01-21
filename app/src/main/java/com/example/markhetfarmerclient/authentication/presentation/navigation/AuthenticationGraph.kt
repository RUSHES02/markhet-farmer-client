package com.example.markhetfarmerclient.authentication.presentation.navigation

import android.util.Log
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetfarmerclient.authentication.presentation.AuthDetailsScreen
import com.example.markhetfarmerclient.authentication.presentation.LanguageScreen
import com.example.markhetfarmerclient.authentication.presentation.MobileNumScreen
import com.example.markhetfarmerclient.authentication.presentation.OtpScreen
import com.example.markhetfarmerclient.authentication.presentation.WrongUser
import com.example.markhetfarmerclient.authentication.presentation.viewModel.AuthenticationViewModel
import com.example.markhetfarmerclient.authentication.presentation.viewModel.OtpAction
import com.example.markhetfarmerclient.core.presentation.navigation.AuthenticationGraph
import com.example.markhetfarmerclient.core.presentation.navigation.AppNavGraph
import com.example.markhetfarmerclient.core.presentation.navigation.sharedViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.authenticationGraph(
	navController: NavHostController,
)  {
	navigation<AuthenticationGraph>(
		startDestination = LanguageScreen,
	){
		val TAG = "AuthGraph"
		
		composable<LanguageScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			LanguageScreen(
				onNextClick = { language ->
					authenticationViewModel.saveLanguage(
						lang = language
					)
					navController.navigate(MobileNumScreen)
				},
			)
		}
		
		composable<MobileNumScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			val sendOtpState by authenticationViewModel.sendOtpState.collectAsState()
			MobileNumScreen(
				onSendOtp = { mobileNumber ->
					authenticationViewModel.sendOtp(mobileNumber)
					authenticationViewModel.saveMobileNumber(mobileNumber)
				},
				onSuccess = {
					navController.navigate(OtpScreen)
				},
				sendOtpState = sendOtpState
			)
		}
		
		composable<OtpScreen> {entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			val authenticationState by authenticationViewModel.authenticationState.collectAsState()
			val sendOtpState by authenticationViewModel.sendOtpState.collectAsState()
			val state by authenticationViewModel.state.collectAsStateWithLifecycle()
			val focusRequesters = remember {
				List(4) { FocusRequester() }
			}
			val focusManager = LocalFocusManager.current
			val keyboardManager = LocalSoftwareKeyboardController.current
			val mobileNumber = authenticationViewModel.onBoardingUserState.collectAsState().value.user.mobileNumber
			LaunchedEffect(state.focusedIndex) {
				state.focusedIndex?.let { index ->
					focusRequesters.getOrNull(index)?.requestFocus()
				}
			}
			LaunchedEffect(state.code, keyboardManager) {
				val allNumbersEntered = state.code.none { it == null }
				if(allNumbersEntered) {
					focusRequesters.forEach {
						it.freeFocus()
					}
					focusManager.clearFocus()
					keyboardManager?.hide()
				}
			}
			OtpScreen(
				onVerifyClick = { context, otpCode ->
					authenticationViewModel.checkUser(
						context = context,
						otp = otpCode
					)
				},
				mobileNumber = mobileNumber,
				onResendOtp = {  ->
					authenticationViewModel.sendOtp(mobileNumber)
					authenticationViewModel.saveMobileNumber(mobileNumber)
				},
				onLoginSuccess = {
					Log.d(TAG, "login process")
					navController.navigate(AppNavGraph)
				},
				onVerifyOtpSuccess = {
					Log.d(TAG, "signup process")
					navController.navigate(AuthDetailsScreen)
				},
				onWrongUser = {
					Log.d(TAG, "signup process")
					navController.navigate(WrongUser)
				},
				sendOtpState = sendOtpState,
				authenticationState = authenticationState,
				state = state,
				focusRequesters = focusRequesters,
				onAction = { action ->
					when(action) {
						is OtpAction.OnEnterNumber -> {
							if(action.number != null) {
								focusRequesters[action.index].freeFocus()
							}
						}
						else -> Unit
					}
					authenticationViewModel.onAction(action)
				},
			)
		}
		
		composable<AuthDetailsScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			val filteredVillages by authenticationViewModel.pincodeInfoList.collectAsState()
			val authState by authenticationViewModel.authenticationState.collectAsState()
			AuthDetailsScreen(
				onRegisterClick = { name, pincode, village, selectedCrops, selectedExtraCrops ->
					authenticationViewModel.saveAuthDetails(
						name = name,
						pincode = pincode,
						village = village
					)
					authenticationViewModel.saveCropSelection(
						selectedCrops = selectedCrops,
						selectedExtraCrops = selectedExtraCrops
					)
					authenticationViewModel.signUpUser()
				},
				getPincodeInfo = {
					authenticationViewModel.getPincodeInfoList(it)
				},
				villageList = filteredVillages,
				authState = authState,
				onSuccess = {
					navController.navigate(AppNavGraph)
				},
			)
		}
		
		composable<WrongUser>{
			WrongUser()
		}
	}
}

@Serializable
object MobileNumScreen

@Serializable
object AuthDetailsScreen

@Serializable
object OtpScreen

@Serializable
object LanguageScreen

@Serializable
object WrongUser