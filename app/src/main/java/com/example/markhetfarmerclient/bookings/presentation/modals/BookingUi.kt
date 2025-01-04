package com.example.markhetfarmerclient.bookings.presentation.modals

import com.example.markhetfarmerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.home.domain.modal.Crop
import com.example.markhetfarmerclient.home.domain.modal.toCropOverviewUi
import com.example.markhetfarmerclient.bookings.domain.modal.CropProfileStatus
import com.example.markhetfarmerclient.bookings.presentation.utils.getFriendlyDate

data class BookingUi(
	val createdAt: String,
	val reservationId: String,
	val price: String,
	val reservationDate: String,
	val status: CropProfileStatus,
	val updatedAt: String,
	val crop: CropOverviewUi
)

fun <crop: Crop>Booking<crop>.toBookingUi(): BookingUi {
	return BookingUi(
		createdAt = createdAt,
		reservationId = reservationId,
		price = "₹ ${price}",
		reservationDate = getFriendlyDate(reservationDate),
		status = status,
		updatedAt = updatedAt,
		crop = crop!!.toCropOverviewUi()
	)
}
