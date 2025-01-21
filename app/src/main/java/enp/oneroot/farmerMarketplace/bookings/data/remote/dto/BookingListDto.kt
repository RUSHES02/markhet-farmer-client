package enp.oneroot.farmerMarketplace.bookings.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class BookingListDto(
	val status: Int,
	val message: String,
	val data: List<BookingDto> = emptyList()
)
