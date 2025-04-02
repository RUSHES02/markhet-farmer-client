package enp.oneroot.farmerMarketplace.profile.presentation.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.farmerMarketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.farmerMarketplace.core.presentation.navigation.AuthenticationGraph
import enp.oneroot.farmerMarketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.farmerMarketplace.crops.presentation.ManageCropsScreen
import enp.oneroot.farmerMarketplace.home.presentation.navigation.ManageCrops
import enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation.MainContainer
import enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation.ProfileNavGraph
import enp.oneroot.farmerMarketplace.profile.presentation.ProfileScreen
import enp.oneroot.farmerMarketplace.profile.presentation.viewModel.ProfileViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.profileNavGraph(
	navController: NavHostController,
	toBookings: () -> Unit,
	parentNavHost: NavHostController,
	notificationRoute: NotificationRoutes? = null
){
	navigation<ProfileNavGraph>(
		startDestination = Profile
	){
		composable<Profile> { entry ->
			val profileViewModel: ProfileViewModel = entry.sharedViewModel<ProfileViewModel>(navController)
			val context = LocalContext.current
			val languageState = profileViewModel.updateLanguage.collectAsState()
			val farmerDetails = profileViewModel.farmerFlow.value
			val logoutState = profileViewModel.logoutState.collectAsState().value
			LaunchedEffect(logoutState) {
				if (logoutState.success){
//					parentNavHost.navigate(AuthenticationGraph){
//						popUpTo(MainContainer){
//							inclusive = true
//						}
//					}
				}
			}
			
			ProfileScreen(
				updateLanguage = profileViewModel::updateLanguage,
				languageState = languageState.value,
				farmerDetails = farmerDetails,
				logout = {
					profileViewModel.logout(context)
				},
				getBuyerDetails = profileViewModel::getBuyerDetails,
				toBookings = {
					toBookings()
				},
				manageCrops = {
					navController.navigate(ManageCrops)
				},
			)
		}
		
		composable<ManageCrops>{ entry ->
			val profileViewModel: ProfileViewModel = entry.sharedViewModel<ProfileViewModel>(navController)
			val farmerDetails = profileViewModel.farmerFlow.value
			val savedCropListState = profileViewModel.savedCropListState.collectAsState().value
			val createCropState = profileViewModel.createCropState.collectAsState().value
			val deleteCropState = profileViewModel.deleteCropState.collectAsState().value
			LaunchedEffect(Unit) {
				profileViewModel.getSavedCrops()
			}
			ManageCropsScreen(
				savedCropList = savedCropListState.cropList,
				onDelete = { cropType, cropId ->
					profileViewModel.deleteCrop(cropType, cropId)
				},
				addCrop = { newCrop ->
					profileViewModel.createCrops(newCrop)
				},
				navController = navController,
				createCropState = createCropState,
				deleteCropState = deleteCropState,
				extraCropList = farmerDetails?.extraCrops ?: emptyList()
			)
		}
	}
}

@Serializable
object Profile