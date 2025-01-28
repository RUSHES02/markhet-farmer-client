package enp.oneroot.farmerMarketplace.calls.domain.modal

data class Caller(
	val createdAt: String = "",
	val dailyPrices: List<DailyPrice> = emptyList<DailyPrice>(),
	val id: String = "",
	val identity: String = "",
	val name: String? = null,
	val taluk: String = ""
)