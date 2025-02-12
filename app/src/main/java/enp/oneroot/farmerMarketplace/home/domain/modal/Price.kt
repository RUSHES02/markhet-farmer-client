package enp.oneroot.farmerMarketplace.home.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes

data class Price(
	val cropType: CropTypes,
	val cropVariety: String? = null,
	val id: String = "",
	val price: Double? = null,
	val updatedAt: String = "",
	val buyer: Buyer
)
