package com.example.markhetfarmerclient.bookings.presentation.state

import com.example.markhetfarmerclient.bookings.domain.modal.Booking

data class BookingListState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val bookingsList: List<Booking> = emptyList<Booking>()
)