package com.example.markhetfarmerclient.bookings.presentation.mapper

import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.bookings.presentation.modals.BookingUi
import com.example.markhetfarmerclient.bookings.presentation.utils.getFriendlyDate
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.modal.BuyerOverviewUI
import com.example.markhetfarmerclient.core.presentation.utils.DateCalculator

fun Booking.toBookingUi(): BookingUi {
	return BookingUi(
		createdAt = createdAt,
		reservationId = reservationId,
		reservationDate = getFriendlyDate(
			reservationDate
		),
		status = status,
		updatedAt = updatedAt,
		buyer = this.toBuyerOverUi()
	)
}

fun Booking.toBuyerOverUi(): BuyerOverviewUI {
	fun extractName(): String {
		return buyer.name?.split(" ")[0] ?: "--"
	}

	fun setPrice(): String {
		val unitMap = mapOf(
			CropTypes.TENDER_COCONUT to "nut",
			CropTypes.DRY_COCONUT to "kg",
			CropTypes.TURMERIC to "kg",
			CropTypes.BANANA to "kg"
		)
		return "₹ $price/${unitMap[cropType]}"
	}

	fun setLastUpdated(): String {
		val days = DateCalculator.daysBefore(updatedAt)
		return "Updated $days days ago"
	}
	return BuyerOverviewUI(
		name = extractName(),
		isBuyerVerified = buyer.isVerified,
		price = setPrice(),
		lastUpdated = setLastUpdated(),
		taluk = buyer.taluk ?: "",
		buyerId = buyer.buyerId,
		mobileNumber = buyer.mobileNumber,
		cropTypes = cropType,
	)
}
