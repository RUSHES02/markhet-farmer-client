package enp.oneroot.farmerMarketplace.bookings.data.remote.dto

data class BookingResponse(
	val data: BookingDto,
	val message: String,
	val status: Int
)
