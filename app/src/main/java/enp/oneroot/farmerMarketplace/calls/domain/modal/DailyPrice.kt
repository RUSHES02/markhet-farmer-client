package enp.oneroot.farmerMarketplace.calls.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes

data class DailyPrice(
	val updatedAt: String,
	val cropType: CropTypes,
	val cropVariety: String,
	val id: String,
	val price: Double,
)
