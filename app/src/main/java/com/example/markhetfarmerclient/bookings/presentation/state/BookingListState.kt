package com.example.markhetfarmerclient.bookings.presentation.state

import com.example.markhetfarmerclient.home.domain.modal.Crop
import com.example.markhetfarmerclient.bookings.domain.modal.Booking

data class BookingListState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: List<Booking<out Crop>> = emptyList<Booking<out Crop>>()
)