package enp.oneroot.farmerMarketplace.bookings.presentation.state

import enp.oneroot.farmerMarketplace.bookings.domain.modal.Booking

data class BookingListState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val bookingsList: List<Booking> = emptyList<Booking>()
)