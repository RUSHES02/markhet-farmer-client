package enp.oneroot.farmerMarketplace.authentication.presentation.state

import enp.oneroot.farmerMarketplace.authentication.domain.modal.StreamToken

data class GetStreamTokenState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: StreamToken? = StreamToken(),
)
