package enp.oneroot.farmerMarketplace.calls.presentation.state

import enp.oneroot.farmerMarketplace.calls.domain.modal.Call

data class CreateCallState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val phoneNumber: String = "",
)
