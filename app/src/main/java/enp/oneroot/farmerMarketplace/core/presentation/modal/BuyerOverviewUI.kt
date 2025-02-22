package enp.oneroot.farmerMarketplace.core.presentation.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.home.presentation.modals.PriceUi

data class BuyerOverviewUI(
	val name: String,
	val isBuyerVerified: Boolean = false,
	val price: String,
	val subHeading: List<String?>,
	val lastUpdated: String,
	val cropId: String? = null,
	val buyerId: String,
	val cropType: CropTypes?,
	val dailyPrices: List<PriceUi> = emptyList<PriceUi>(),
)