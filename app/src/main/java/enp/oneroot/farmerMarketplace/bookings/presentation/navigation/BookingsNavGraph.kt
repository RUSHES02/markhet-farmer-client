package enp.oneroot.farmerMarketplace.bookings.presentation.navigation

import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.farmerMarketplace.bookings.presentation.BookingsScreen
import enp.oneroot.farmerMarketplace.bookings.presentation.viewModel.BookingsViewModel
import enp.oneroot.farmerMarketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation.BookingsNavGraph
import kotlinx.serialization.Serializable

fun NavGraphBuilder.bookingsNavGraph(
	navHostController: NavHostController,
){
	navigation<BookingsNavGraph>(
		startDestination = BookingsScreen,
	) {
		composable<BookingsScreen> {
			val bookingsViewModel: BookingsViewModel = it.sharedViewModel<BookingsViewModel>(navHostController)
			val savedCropListState = bookingsViewModel.savedCropListState.collectAsState().value
			val bookingsListState = bookingsViewModel.currentBookingList.collectAsState().value
			val updateReservationState = bookingsViewModel.updateReservationState.collectAsState().value
			val serviceNumberState = bookingsViewModel.serviceCallState.collectAsState().value
			BookingsScreen(
				navController = navHostController,
				savedCropListState = savedCropListState,
				bookingsListState = bookingsListState,
				getBookings = { cropType ->
					bookingsViewModel.getBookingsByCrop(cropType)
				},
				updateReservation = { reservationId, status ->
					bookingsViewModel.updateReservationStatus(reservationId, status)
				},
				updateReservationState = updateReservationState,
				serviceNumberState = serviceNumberState,
				createCall = { toId, cropType, cropId ->
					bookingsViewModel.initiateCall(
						toId = toId,
						cropType = cropType,
						cropId = cropId
					)
				},
				clearServiceNumState = bookingsViewModel::clearServiceState
			)
		}
	}
}

@Serializable
object BookingsScreen