package enp.oneroot.farmerMarketplace.bookings.presentation.state

import enp.oneroot.farmerMarketplace.bookings.domain.modal.Booking
import enp.oneroot.farmerMarketplace.bookings.domain.modal.BookingStatus

data class BookingState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Booking? = null,
	val status: BookingStatus = BookingStatus.INITIATED
)
