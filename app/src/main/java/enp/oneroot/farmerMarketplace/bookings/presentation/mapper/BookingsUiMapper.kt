package enp.oneroot.farmerMarketplace.bookings.presentation.mapper

import android.content.Context
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.bookings.domain.modal.Booking
import enp.oneroot.farmerMarketplace.bookings.presentation.modals.BookingUi
import enp.oneroot.farmerMarketplace.bookings.presentation.utils.getFriendlyDate
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.modal.BuyerOverviewUI
import enp.oneroot.farmerMarketplace.core.presentation.utils.DateCalculator

fun Booking.toBookingUi(context: Context): BookingUi {
	return BookingUi(
		createdAt = createdAt,
		reservationId = reservationId,
		reservationDate = getFriendlyDate(
			reservationDate
		),
		status = status,
		updatedAt = updatedAt,
		buyer = this.toBuyerOverUi(context)
	)
}

fun Booking.toBuyerOverUi(context: Context): BuyerOverviewUI {
	fun extractName(): String {
		return buyer.name?.split(" ")[0] ?: "--"
	}

	fun setPrice(): String {
		return if (cropType != null) {
			val unitMap = mapOf(
				CropTypes.TENDER_COCONUT to "nut",
				CropTypes.DRY_COCONUT to "kg",
				CropTypes.TURMERIC to "kg",
				CropTypes.BANANA to "kg"
			)
			 "₹ $price/${unitMap[cropType]}"
		}else {
			"₹ --"
		}
	}

	fun setLastUpdated(context: Context): String {
		val days = DateCalculator.daysBefore(updatedAt)
		return context.getString(R.string.updated_days_ago, days)
	}
	return BuyerOverviewUI(
		name = extractName(),
		isBuyerVerified = buyer.isVerified,
		subHeading = listOf(buyer.taluk, crop?.variety),
		lastUpdated = setLastUpdated(context),
		buyerId = buyer.buyerId,
		cropType = cropType,
	)
}
