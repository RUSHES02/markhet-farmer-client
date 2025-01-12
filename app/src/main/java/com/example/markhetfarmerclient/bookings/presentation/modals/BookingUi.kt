package com.example.markhetfarmerclient.bookings.presentation.modals

import com.example.markhetfarmerclient.bookings.domain.modal.BookingStatus
import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.bookings.presentation.utils.getFriendlyDate
import com.example.markhetfarmerclient.core.presentation.modal.BuyerOverviewUI

data class BookingUi(
	val createdAt: String,
	val reservationId: String,
	val price: String,
	val reservationDate: String,
	val status: BookingStatus,
	val updatedAt: String,
	val buyer: BuyerOverviewUI
)

//fun Booking.toBookingUi(): BookingUi {
//	return BookingUi(
//		createdAt = createdAt,
//		reservationId = reservationId,
//		price = "₹ ${price}",
//		reservationDate = getFriendlyDate(
//			reservationDate
//		),
//		status = status,
//		updatedAt = updatedAt,
//		buyer = buyer()
//	)
//}

