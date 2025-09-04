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
import enp.oneroot.farmerMarketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.farmerMarketplace.home.presentation.HomeScreen
import enp.oneroot.farmerMarketplace.crops.presentation.ManageCropsScreen
import enp.oneroot.farmerMarketplace.home.presentation.RthCheckScreen
import enp.oneroot.farmerMarketplace.home.presentation.viewModel.HomeViewModel
import enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation.HomeNavGraph
import enp.oneroot.farmerMarketplace.marketPrices.presentation.MarketPriceScreen
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.homeNavGraph(
	navController: NavHostController,
	buyerId: String? = null,
	notificationRoute: NotificationRoutes? = null,
	rth: CropTypes? = null,
	showBottomBar: (Boolean) -> Unit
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
			val updateFarmsState = homeViewModel.farmsState.collectAsState().value
			val cropState = homeViewModel.cropDetailsState.collectAsState()
			val currentPriceList = homeViewModel.currentPriceList.collectAsState().value
			val callState = homeViewModel.callState.collectAsState().value
			val updateCropState = homeViewModel.updateCropState.collectAsState().value
			val buyerRecommendationState = homeViewModel.buyerRecommendationState.collectAsState().value
			val showMarketPrices = homeViewModel.showMarketPrice.collectAsState().value
			LaunchedEffect(Unit) {
				homeViewModel.getSavedCrops()
				homeViewModel.getFarmerDetails()
				Log.d("HomeScreen", "RTH: ${savedCropListState.cropList}")

			}
			
			LaunchedEffect(currentPriceList) {
				Log.d(TAG, "PriceState: $currentPriceList")
			}
			LaunchedEffect(farmerDetails) {
				Log.d(TAG,"getFarmerDetails $farmerDetails")
			}
			LaunchedEffect(Unit) {
				// enable the bottom bar for this screen
				showBottomBar(true)
				// if the view model is initialized and a deep link is present, navigate to the farm details screen
				if (homeViewModel.initialize.value) {
					notificationRoute?.let {
						if (it == NotificationRoutes.PRICE) navController.navigate(MarketPrices)
						homeViewModel.initialize.value = false
					}
				}
			}
			LaunchedEffect(savedCropListState.loading) {
				if (!savedCropListState.loading){
					if (homeViewModel.initialize.value) {
						rth?.let {
							if (savedCropListState.cropList.find { crop -> crop.cropType == it } != null) {
								navController.navigate(RthCheckScreen)
							}
							Log.d("HomeScreen", "RTH: ${savedCropListState.cropList}")

							Log.d("HomeScreen", "RTH: $rth || ${savedCropListState.cropList.find { crop -> crop.cropType == it }}")
							homeViewModel.initialize.value = false
						}
					}
				}
			}
			HomeScreen(
				farmer = farmerDetails,
				isFirstSession = isFirstSession,
				savedCropListState = savedCropListState,
				farmsState = updateFarmsState,
				getCropDetails = { cropType, cropId ->
					homeViewModel.getCropById(cropType, cropId)
				},
				updateCrop = { crop ->
					Log.d("homeNavGraph", "createHarvestHistory: $crop")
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
				callState = callState,
				createCall = { toId, cropType, cropId ->
					homeViewModel.initiateCall(
						toId = toId,
						cropType = cropType,
						cropId = cropId
					)
				},
				clearCallState = homeViewModel::clearCallState,
				deepLinkBuyerId = buyerId,
				getBuyerRecom = { buyerId ->
					homeViewModel.getBuyerRecommendation(buyerId)
				},
				buyerRecomState = buyerRecommendationState,
				showMarketPrices = showMarketPrices
			)
		}
		
		composable<ManageCrops>{ entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val farmerDetails = homeViewModel.farmerDetails.collectAsState().value
			val savedCropListState = homeViewModel.savedCropListState.collectAsState().value
			val createCropState = homeViewModel.createCropState.collectAsState().value
			val deleteCropState = homeViewModel.deleteCropState.collectAsState().value
			LaunchedEffect(Unit) {
				showBottomBar(false)
			}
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
			LaunchedEffect(Unit) {
				showBottomBar(false)
			}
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

		composable<RthCheckScreen> {entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val cropState = homeViewModel.updateCropState.collectAsState().value

			LaunchedEffect(Unit) {
				showBottomBar(false)
				Log.d("RthCheckScreen", "RTH: $rth")
			}

			LaunchedEffect(cropState.success) {
				if (cropState.success){
					navController.popBackStack()
					homeViewModel.clearCropState()
				}
			}
			RthCheckScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                cropType = rth!!,
                rthInDays = { days ->
					homeViewModel.confirmRTH(
						cropType = rth,
						readyInDays = days
					)
				},
				isLoading = cropState.loading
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

@Serializable
object RthCheckScreen
