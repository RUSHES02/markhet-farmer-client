package enp.oneroot.farmerMarketplace.authentication.presentation.navigation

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
import enp.oneroot.farmerMarketplace.authentication.presentation.AuthDetailsScreen
import enp.oneroot.farmerMarketplace.authentication.presentation.LanguageScreen
import enp.oneroot.farmerMarketplace.authentication.presentation.MobileNumScreen
import enp.oneroot.farmerMarketplace.authentication.presentation.OtpScreen
import enp.oneroot.farmerMarketplace.authentication.presentation.WrongUser
import enp.oneroot.farmerMarketplace.authentication.presentation.viewModel.AuthenticationViewModel
import enp.oneroot.farmerMarketplace.authentication.presentation.viewModel.OtpAction
import enp.oneroot.farmerMarketplace.core.presentation.navigation.AuthenticationGraph
import enp.oneroot.farmerMarketplace.core.presentation.navigation.AppNavGraph
import enp.oneroot.farmerMarketplace.core.presentation.navigation.sharedViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.authenticationGraph(
	navController: NavHostController,
)  {
	navigation<AuthenticationGraph>(
		startDestination = LanguageScreen,
	){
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

		//Navigation route for mobile number screen
		composable<enp.oneroot.marketplace.authentication.presentation.navigation.MobileNumScreen> { entry ->
			val authenticationViewModel: enp.oneroot.marketplace.authentication.presentation.viewModel.AuthenticationViewModel = entry.sharedViewModel<enp.oneroot.marketplace.authentication.presentation.viewModel.AuthenticationViewModel>(navController)
			// Collect authentication-related state values
			val sendOtpState by authenticationViewModel.sendOtpState.collectAsState()
			// Collect authentication-related state values
			val authenticationState by authenticationViewModel.authenticationState.collectAsState()
//			val state by authenticationViewModel.state.collectAsStateWithLifecycle()
			val otpLoading = authenticationViewModel.isOtpLoading.collectAsState().value
			val mobileNumber = authenticationViewModel.onBoardingUserState.collectAsState().value.user.mobileNumber
			//list of 4 focus requester for 4 digits of the otp
			enp.oneroot.marketplace.authentication.presentation.MobileNumScreen(
				onSendOtp = { mobileNumber ->
					// Send OTP to the provided mobile number
					authenticationViewModel.sendOtp(mobileNumber)
					// Save the mobile number to the ViewModel
					authenticationViewModel.saveMobileNumber(mobileNumber)
				},
				onSuccess = {
					// Navigate to the OTP screen
					navController.navigate(AppNavGraph)
				},
				onBackClick = {
					// Navigate back to the previous screen
					navController.popBackStack()
				},
				onVerifyClick = { context, otpCode ->
					// Verify the OTP code using the AuthenticationViewModel
					authenticationViewModel.checkUser(
						context = context,
						otp = otpCode
					)
				},
				sendOtpState = sendOtpState,
				onResendOtp = { ->
					// Resend OTP if needed
					authenticationViewModel.sendOtp(mobileNumber)
					// Save the mobile number to the ViewModel
					authenticationViewModel.saveMobileNumber(mobileNumber)
				},
				onLoginSuccess = {
					// Navigate to the app navigation graph if the user already exists
					navController.navigate(AppNavGraph)
				},
				onVerifyOtpSuccess = {
					// Navigate to the authentication details screen for new users
					navController.navigate(AuthDetailsScreen)
				},
				onWrongUser = {
					// Navigate to the wrong user screen for farmers
					navController.navigate(WrongUser)
				},
				authenticationState = authenticationState,
				clearOtpState = authenticationViewModel::clearOTPState,
				otpLoadingState = otpLoading,
			)
		}

		//Navigation route for auth details screen
		composable<enp.oneroot.marketplace.authentication.presentation.navigation.AuthDetailsScreen> { entry ->
			val authenticationViewModel: enp.oneroot.marketplace.authentication.presentation.viewModel.AuthenticationViewModel = entry.sharedViewModel<enp.oneroot.marketplace.authentication.presentation.viewModel.AuthenticationViewModel>(navController)
			// Collect authentication-related state values
			val authState by authenticationViewModel.authenticationState.collectAsState()
			val filteredVillages by authenticationViewModel.pincodeInfoList.collectAsState()
			val stateListState by authenticationViewModel.statesList.collectAsState()
			val districtListState by authenticationViewModel.districtList.collectAsState()
			val talukListState by authenticationViewModel.taluksList.collectAsState()
			val villageListState by authenticationViewModel.villagesList.collectAsState()

			enp.oneroot.marketplace.authentication.presentation.AuthDetailsScreen(
				saveQ1Details = { name, state, district, taluk, village, profileImage ->
					// Save authentication details to the ViewModel
					authenticationViewModel.saveQ1details(
						name = name,
						state = state,
						district = district,
						taluk = taluk,
						village = village,
						profileImage = profileImage
					)
				},
				onRegister = { crops ->
					authenticationViewModel.saveQ2Details(crops)
				},
				onSuccess = {
					// Navigate to the app navigation graph
					navController.navigate(AppNavGraph)
				},
				authState = authState,
				villageList = filteredVillages,
				getStates = {
					authenticationViewModel.getStates()
				},
				stateListState = stateListState,
				getDistricts = { state ->
					authenticationViewModel.getDistricts(state)
				},
				districtListState = districtListState,
				getTaluks = { state, district ->
					authenticationViewModel.getTaluks(state, district)
				},
				talukListState = talukListState,
				getVillages = { state, district, taluk ->
					authenticationViewModel.getVillages(state, district, taluk)
				},
				getPincode = { state, district, taluk, village ->
					authenticationViewModel.getPincode(state, district, taluk, village)
				},
				villageListState = villageListState,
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