package com.example.markhetfarmerclient.home.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetfarmerclient.core.presentation.navigation.sharedViewModel
import com.example.markhetfarmerclient.home.presentation.HomeScreen
import com.example.markhetfarmerclient.home.presentation.ManageCropsScreen
import com.example.markhetfarmerclient.home.presentation.viewModel.HomeViewModel
import com.example.markhetfarmerclient.mainContainer.presentation.navigation.HomeNavGraph
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.homeNavGraph(
	navController: NavHostController
)  {
	val TAG = "HomeNavGraph"
	navigation<HomeNavGraph>(
		startDestination = HomeScreen,
	){
		composable<HomeScreen> { entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val farmerDetails = homeViewModel.farmerDetails.collectAsState().value
			val savedCropListState = homeViewModel.savedCropListState.collectAsState().value
			val cropState = homeViewModel.cropDetailsState.collectAsState()
			val currentPriceList = homeViewModel.currentPriceList.collectAsState().value
			val serviceNumberState = homeViewModel.serviceCallState.collectAsState().value
			val updateCropState = homeViewModel.updateCropState.collectAsState().value
			LaunchedEffect(Unit) {
				homeViewModel.getSavedCrops()
				homeViewModel.getFarmerDetails()
			}
			
			LaunchedEffect(currentPriceList) {
				Log.d(TAG, "PriceState: $currentPriceList")
			}
			LaunchedEffect(farmerDetails) {
				Log.d(TAG,"getFarmerDetails $farmerDetails")
			}
			HomeScreen(
				farmer = farmerDetails,
				savedCropListState = savedCropListState,
				getCropDetails = { cropType, cropId ->
					homeViewModel.getCropById(cropType, cropId)
				},
				updateCrop = { crop ->
					homeViewModel.updateCrop(crop)
				},
				updateCropState = updateCropState,
				cropState = cropState.value,
				getPrices = { cropType ->
					homeViewModel.getPricesByCrop(cropType)
				},
				priceState = currentPriceList,
				loadNextPrices = { cropType ->
					homeViewModel.loadNextPrices(cropType)
				},
				toManageCropScreen = {
					navController.navigate(ManageCrops)
				},
				serviceNumberState = serviceNumberState,
				createCall = { toId, cropType, ->
					homeViewModel.createCall(
						toId = toId,
						cropType = cropType,
					)
				},
				clearServiceNumState = homeViewModel::clearServiceState
			)
		}
		
		composable<ManageCrops>{ entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val savedCropListState = homeViewModel.savedCropListState.collectAsState().value
			val createCropState = homeViewModel.createCropState.collectAsState().value
			val deleteCropState = homeViewModel.deleteCropState.collectAsState().value
			ManageCropsScreen(
				savedCropList = savedCropListState.cropList,
				onDelete = { cropType, cropId ->
					homeViewModel.deleteCrop(cropType, cropId)
				},
				addCrop = { newCrop ->
					homeViewModel.createCrops(newCrop)
				},
				navController = navController,
				createCropState = createCropState,
				deleteCropState = deleteCropState,
			)
		}
	}
}

@Serializable
object HomeScreen

@Serializable
object ManageCrops
