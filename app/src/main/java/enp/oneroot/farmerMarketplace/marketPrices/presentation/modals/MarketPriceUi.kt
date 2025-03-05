package enp.oneroot.farmerMarketplace.marketPrices.presentation.modals

import enp.oneroot.farmerMarketplace.core.domain.CropTypes

data class MarketPriceUi(
	val cropVariety: String,
	val price: String,
	val marketPriceId: String,
	val cropType: CropTypes
)
