package enp.oneroot.farmerMarketplace.marketPrices.data.remote.dto

data class MarketResponse(
	val status: Int,
	val message: String? = null,
	val data: List<MarketDto> = emptyList<MarketDto>()
)
