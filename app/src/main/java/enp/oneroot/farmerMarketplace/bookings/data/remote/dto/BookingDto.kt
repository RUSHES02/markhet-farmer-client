package enp.oneroot.farmerMarketplace.bookings.data.remote.dto

import enp.oneroot.farmerMarketplace.core.data.networking.CropDtoSerializer
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.CropDto
import enp.oneroot.farmerMarketplace.home.data.remote.dto.BuyerDto
import kotlinx.serialization.Serializable

@Serializable
data class BookingDto(
	val createdAt: String,
	val id: String,
	val price: Double,
	val reservationDate: String? = null,
	val status: String? = null,
	val updatedAt: String,
	val user: BuyerDto,
	val crop:  @Serializable(with = CropDtoSerializer::class) CropDto? = null
)
