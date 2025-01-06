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
	navController: NavHostController
){
	navigation<BookingsNavGraph>(
		startDestination = BookingsListScreen
	){
		composable<BookingsListScreen> {
			val bookingsViewModel: BookingsViewModel = it.sharedViewModel<BookingsViewModel>(navController)
			val bookingListState = bookingsViewModel.bookingsListState.collectAsState().value
			BookingsScreen(
				bookingsListState = bookingListState,
				selectBooking = { reservationId ->
				}
			)
		}
	}
}

@Serializable
object BookingsListScreen