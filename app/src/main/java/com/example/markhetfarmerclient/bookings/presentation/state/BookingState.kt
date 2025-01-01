package com.example.markhetfarmerclient.bookings.presentation.state

import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.home.domain.modal.Crop

data class BookingState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Booking<out Crop>? = null
)
