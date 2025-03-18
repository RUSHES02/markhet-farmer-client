package enp.oneroot.farmerMarketplace.home.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.farmerMarketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.farmerMarketplace.home.presentation.HomeScreen
import enp.oneroot.farmerMarketplace.crops.presentation.ManageCropsScreen
import enp.oneroot.farmerMarketplace.home.presentation.viewModel.HomeViewModel
import enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation.HomeNavGraph
import enp.oneroot.farmerMarketplace.marketPrices.presentation.MarketPriceScreen
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.homeNavGraph(
	navController: NavHostController,
	buyerId: String? = null
)  {
	val TAG = "HomeNavGraph"
	navigation<HomeNavGraph>(
		startDestination = HomeScreen,
	){
		composable<HomeScreen> { entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val farmerDetails = homeViewModel.farmerDetails.collectAsState().value
			val isFirstSession = homeViewModel.isFirstSession.collectAsState().value
			val savedCropListState = homeViewModel.savedCropListState.collectAsState().value
			val updateFarmsState = homeViewModel.updateFarmsState.collectAsState().value
			val cropState = homeViewModel.cropDetailsState.collectAsState()
			val currentPriceList = homeViewModel.currentPriceList.collectAsState().value
			val serviceNumberState = homeViewModel.serviceCallState.collectAsState().value
			val updateCropState = homeViewModel.updateCropState.collectAsState().value
			val buyerRecommendationState = homeViewModel.buyerRecommendationState.collectAsState().value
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
				isFirstSession = isFirstSession,
				savedCropListState = savedCropListState,
				updateFarmsState = updateFarmsState,
				getCropDetails = { cropType, cropId ->
					homeViewModel.getCropById(cropType, cropId)
				},
				updateCrop = { crop ->
					homeViewModel.updateCrop(crop)
				},
				updateCropState = updateCropState,
				clearCropState = homeViewModel::clearCropState,
				cropState = cropState.value,
				getPrices = { cropType ->
					homeViewModel.getPricesByCrop(cropType)
				},
				toMarketPrices = {
					navController.navigate(MarketPrices)
				},
				priceState = currentPriceList,
				loadNextPrices = { cropType ->
					homeViewModel.loadNextPrices(cropType)
				},
				toManageCropScreen = {
					Log.d(TAG, "manage screen")
					navController.navigate(ManageCrops)
				},
				serviceNumberState = serviceNumberState,
				createCall = { toId, cropType, cropId ->
					homeViewModel.initiateCall(
						toId = toId,
						cropType = cropType,
						cropId = cropId
					)
				},
				clearServiceNumState = homeViewModel::clearServiceState,
				deepLinkBuyerId = buyerId,
				getBuyerRecom = { buyerId ->
					homeViewModel.getBuyerRecommendation(buyerId)
				},
				buyerRecomState = buyerRecommendationState,
			)
		}
		
		composable<ManageCrops>{ entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val farmerDetails = homeViewModel.farmerDetails.collectAsState().value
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
				extraCropList = farmerDetails.extraCrops
			)
		}
		
		composable<MarketPrices> {entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val savedCropListState = homeViewModel.savedCropListState.collectAsState().value
			val currentMarketPriceList = homeViewModel.currentMarketPriceList.collectAsState().value
			MarketPriceScreen(
				savedCropListState = savedCropListState,
				getMarketPrice = {cropType ->
					homeViewModel.getMarketPricesByCrop(cropType)
				},
				marketPriceState = currentMarketPriceList,
				onBackClick = {
					navController.popBackStack()
			    },
			)
		}
	}
}

@Serializable
object HomeScreen

@Serializable
object ManageCrops

@Serializable
object MarketPrices
