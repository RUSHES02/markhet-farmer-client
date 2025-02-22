package enp.oneroot.farmerMarketplace.bookings.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer

data class Booking(
	val createdAt: String,
	val reservationId: String,
	val price: Double,
	val reservationDate: String,
	val status: BookingStatus,
	val updatedAt: String,
	val buyer: Buyer,
	val crop: SuperCrop? = null,
	val cropType: CropTypes? = null
)