package enp.oneroot.farmerMarketplace.marketPrices.presentation.state

import enp.oneroot.farmerMarketplace.marketPrices.domain.modals.Market

data class MarketPriceState(
	val loading: Boolean = true,
	val success: Boolean = false,
	val marketList: List<Market> = emptyList(),
)