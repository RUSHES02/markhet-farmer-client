package com.example.markhetfarmerclient.bookings.presentation.state

import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.bookings.domain.modal.BookingStatus

data class BookingState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Booking? = null,
	val status: BookingStatus = BookingStatus.INITIATED
)
