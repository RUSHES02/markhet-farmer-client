package enp.oneroot.farmerMarketplace.bookings.presentation.modals

import enp.oneroot.farmerMarketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.farmerMarketplace.core.presentation.modal.BuyerOverviewUI

data class BookingUi(
	val createdAt: String,
	val reservationId: String,
	val reservationDate: String,
	val status: BookingStatus,
	val updatedAt: String,
	val buyer: BuyerOverviewUI
)

