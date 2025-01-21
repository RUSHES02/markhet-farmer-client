package enp.oneroot.farmerMarketplace.home.presentation.state

import enp.oneroot.farmerMarketplace.home.domain.modal.Price

data class PriceState(
	val success: Boolean = false,
	val priceList: List<Price> = emptyList(),
	val isLoading: Boolean = false,
	val error: String? = null,
	val endReached: Boolean = false,
	val page: Int = 0
)
