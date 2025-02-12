package enp.oneroot.farmerMarketplace.notification.presentation.state

import enp.oneroot.farmerMarketplace.home.domain.modal.Price

data class BuyerNotiState (
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Price? = null
)