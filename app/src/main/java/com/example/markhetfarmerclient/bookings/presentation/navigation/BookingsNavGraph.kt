package com.example.markhetfarmerclient.bookings.presentation.navigation

import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetfarmerclient.bookings.presentation.BookingsScreen
import com.example.markhetfarmerclient.bookings.presentation.viewModel.BookingsViewModel
import com.example.markhetfarmerclient.core.presentation.navigation.sharedViewModel
import com.example.markhetfarmerclient.mainContainer.presentation.navigation.BookingsNavGraph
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
					bookingsViewModel.createCall(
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