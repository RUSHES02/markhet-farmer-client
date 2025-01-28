package enp.oneroot.farmerMarketplace.home.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes

data class Price(
	val cropType: CropTypes,
	val cropVariety: String,
	val id: String = "",
	val price: Double,
	val updatedAt: String = "",
	val buyer: Buyer
)
