package com.example.markhetfarmerclient.profile.presentation.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetfarmerclient.core.presentation.navigation.AuthenticationGraph
import com.example.markhetfarmerclient.core.presentation.navigation.sharedViewModel
import com.example.markhetfarmerclient.home.presentation.ManageCropsScreen
import com.example.markhetfarmerclient.home.presentation.navigation.ManageCrops
import com.example.markhetfarmerclient.mainContainer.presentation.navigation.MainContainer
import com.example.markhetfarmerclient.mainContainer.presentation.navigation.ProfileNavGraph
import com.example.markhetfarmerclient.profile.presentation.ProfileScreen
import com.example.markhetfarmerclient.profile.presentation.viewModel.ProfileViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.profileNavGraph(
	navController: NavHostController,
	toBookings: () -> Unit,
	parentNavHost: NavHostController,
){
	navigation<ProfileNavGraph>(
		startDestination = Profile
	){
		composable<Profile> { entry ->
			val profileViewModel: ProfileViewModel = entry.sharedViewModel<ProfileViewModel>(navController)
			val context = LocalContext.current
			val languageState = profileViewModel.updateLanguage.collectAsState()
			val buyerDetails = profileViewModel.farmerFlow.value
			val logoutState = profileViewModel.logoutState.collectAsState().value
			LaunchedEffect(logoutState) {
				if (logoutState.success){
					parentNavHost.navigate(AuthenticationGraph){
						popUpTo(MainContainer){
							inclusive = true
						}
					}
				}
			}
			
			ProfileScreen(
				updateLanguage = profileViewModel::updateLanguage,
				languageState = languageState.value,
				farmerDetails = buyerDetails,
				logout = {
					profileViewModel.logout(context)
				},
				getBuyerDetails = profileViewModel::getBuyerDetails,
				toBookings = {
					toBookings()
				},
				manageCrops = {}
			)
		}
		
		composable<ManageCrops>{ entry ->
			val profileViewModel: ProfileViewModel = entry.sharedViewModel<ProfileViewModel>(navController)
			val savedCropListState = profileViewModel.savedCropListState.collectAsState().value
			val createCropState = profileViewModel.createCropState.collectAsState().value
			val deleteCropState = profileViewModel.deleteCropState.collectAsState().value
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
			)
		}
	}
}

@Serializable
object Profile