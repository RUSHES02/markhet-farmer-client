package enp.oneroot.farmerMarketplace.marketPrices.domain.modals

import enp.oneroot.farmerMarketplace.core.domain.CropTypes

data class MarketPrice(
	val createdAt: String,
	val cropName: CropTypes,
	val cropVariety: String,
	val id: String,
	val price: Float,
	val updatedAt: String
)