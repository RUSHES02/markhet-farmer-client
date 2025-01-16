package com.example.markhetfarmerclient.bookings.presentation.modals

import com.example.markhetfarmerclient.bookings.domain.modal.BookingStatus
import com.example.markhetfarmerclient.core.presentation.modal.BuyerOverviewUI

data class BookingUi(
	val createdAt: String,
	val reservationId: String,
	val reservationDate: String,
	val status: BookingStatus,
	val updatedAt: String,
	val buyer: BuyerOverviewUI
)

