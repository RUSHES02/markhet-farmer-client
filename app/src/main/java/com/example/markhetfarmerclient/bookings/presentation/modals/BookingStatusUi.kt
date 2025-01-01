package com.example.markhetfarmerclient.bookings.presentation.modals

import com.example.markhetfarmerclient.bookings.domain.modal.BookingStatus
import com.example.markhetfarmerclient.bookings.presentation.components.StatusBarType

data class BookingStatusUi(
	val status: BookingStatus,
	val heading: String,
	val subheading: String,
	val barType: StatusBarType
)
