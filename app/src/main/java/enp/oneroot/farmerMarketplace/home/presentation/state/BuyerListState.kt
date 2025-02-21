package enp.oneroot.farmerMarketplace.home.presentation.state

import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer

data class BuyerListState(
	val success: Boolean = false,
	val priceList: List<Buyer> = emptyList(),
	val isLoading: Boolean = false,
	val error: String? = null,
	val endReached: Boolean = false,
	val page: Int = 0
)
