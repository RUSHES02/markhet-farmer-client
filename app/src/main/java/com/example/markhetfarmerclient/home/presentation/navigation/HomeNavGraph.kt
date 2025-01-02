package com.example.markhetfarmerclient.home.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.example.markhetfarmerclient.home.presentation.HomeScreen
import com.example.markhetfarmerclient.bookings.presentation.CreateBookingScreen
import com.example.markhetfarmerclient.bookings.presentation.viewModel.CreateBookingViewModel
import com.example.markhetfarmerclient.core.presentation.navigation.sharedViewModel
import com.example.markhetfarmerclient.home.presentation.FarmDetailsScreen
import com.example.markhetfarmerclient.home.presentation.FiltersScreen
import com.example.markhetfarmerclient.home.presentation.viewModel.HomeViewModel
import com.example.markhetfarmerclient.mainContainer.presentation.navigation.HomeNavGraph
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.homeNavGraph(
	navController: NavHostController
)  {
	navigation<HomeNavGraph>(
		startDestination = HomeScreen,
	){
		composable<HomeScreen> { entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val farmerDetails = homeViewModel.farmerFlow.value
			LaunchedEffect(farmerDetails) {
				Log.d("HomeNavGraph", "homeNavGraph: $farmerDetails")
			}
			Text(
				text = "Home"
			)
		}
		
		composable<FilterScreen>{ entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val filtersState = homeViewModel.filtersState.collectAsState().value
			FiltersScreen(
				navController = navController,
				cropType = homeViewModel.cropType,
				setHarvestedFilter = { selected ->
					homeViewModel.setHarvestedFilter(selected)
				},
				setVerifiedFilter = { selected ->
					homeViewModel.setVerifiedFarmFilter(selected)
				},
				setLocationFilter = { districtList, talukList ->
					homeViewModel.setLocationsFilter(districtList, talukList)
				},
				setVarietyFilter = {varietyList ->
					homeViewModel.setVarietyFilter(varietyList)
				},
				setTurmericFilter = { polishedType, turmericType ->
					homeViewModel.setTurmericFilters(polishedType, turmericType)
				},
				applyFilters = homeViewModel::applyFilters,
				filtersState = filtersState,
			)
		}
		
		composable<FarmDetails>(
			deepLinks = listOf(
				navDeepLink<FarmDetails>(
					basePath = "https://oneroot.farm/{crop_id}"
				)
			)
		){ entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
		}
		
		composable<CreateReservationScreen> {
			val args = it.toRoute<CreateReservationScreen>()
			val createReservationViewModel: CreateBookingViewModel = it.sharedViewModel<CreateBookingViewModel>(navController)
			val createReservationState by createReservationViewModel.createReservationState.collectAsState()
			CreateBookingScreen(
				navController = navController,
				cropId = args.cropId,
				initialPrice = args.initialPrice,
				createReservation = { cropId, price, reservationDate ->
					createReservationViewModel.createReservation(
						cropId = cropId,
						price = price,
						reservationDate = reservationDate
					)
				},
				createReservationState = createReservationState,
			)
		}
	}
}

@Serializable
object HomeScreen

@Serializable
object FilterScreen

@Serializable
data class FarmDetails(
	@SerialName("crop_id")
	val cropId: String
)

@Serializable
data class CreateReservationScreen(
	val cropId: String,
	val initialPrice: Double
)