package enp.oneroot.farmerMarketplace.marketPrices.presentation.modals

data class MarketUi (
	val marketId: String,
	val name: String,
	val lastUpdated: String,
	val marketPrices: List<MarketPriceUi>
)