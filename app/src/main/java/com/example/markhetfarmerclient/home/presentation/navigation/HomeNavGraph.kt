package com.example.markhetfarmerclient.home.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetfarmerclient.core.presentation.navigation.sharedViewModel
import com.example.markhetfarmerclient.home.presentation.HomeScreen
import com.example.markhetfarmerclient.home.presentation.ManageCropsScreen
import com.example.markhetfarmerclient.home.presentation.state.GetCropState
import com.example.markhetfarmerclient.home.presentation.state.PriceState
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
			val farmerDetails = homeViewModel.farmerDetails.value
			val savedCropListState = homeViewModel.savedCropListState.collectAsState().value
			val firstCrop = savedCropListState.cropList.firstOrNull()
			val cropState = if (firstCrop != null) {
				homeViewModel
					.getCropState(
						cropType = firstCrop.cropType!!,
						id = firstCrop.cropId!!
					)
					.collectAsState()
			} else {
				mutableStateOf(GetCropState())
			}
			val currentPriceList = homeViewModel.currentPriceList.collectAsState().value
			val priceState = if (firstCrop != null) {
				homeViewModel
					.getPricesByCrop(
						cropName = firstCrop.cropType!!
					)
					.collectAsState()
			} else {
				mutableStateOf(PriceState())
			}
			
			LaunchedEffect(Unit) {
				homeViewModel.getSavedCrops()
				homeViewModel.getFarmerDetails()
			}
			HomeScreen(
				savedCropListState = savedCropListState,
				getCropDetails = { cropType, cropId ->
					homeViewModel.getCropState(cropType, cropId)
				},
				cropState = cropState.value,
				getPrices = { cropType ->
					homeViewModel.getPricesByCrop(cropType)
				},
				priceState = priceState.value,
				loadNextPrices = { cropType ->
					homeViewModel.loadNextPrices(cropType)
				},
				toManageCropScreen = {
					navController.navigate(ManageCrops)
				}
			)
		}
		
		composable<ManageCrops>{ entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val savedCropListState = homeViewModel.savedCropListState.collectAsState().value
			ManageCropsScreen(
				savedCropList = savedCropListState.cropList,
				onDelete = {  },
				addCrops = { newCrop ->
					homeViewModel.createCrops(newCrop)
				},
				navController = navController
			)
		}
	}
}

@Serializable
object HomeScreen

@Serializable
object ManageCrops
