package com.example.markhetfarmerclient.bookings.presentation.modals

import com.example.markhetfarmerclient.bookings.domain.modal.BookingStatus
import com.example.markhetfarmerclient.home.presentation.components.CropStatusBarType

data class BookingStatusUi(
	val status: BookingStatus,
	val heading: String,
	val subheading: String,
	val barType: CropStatusBarType
)
