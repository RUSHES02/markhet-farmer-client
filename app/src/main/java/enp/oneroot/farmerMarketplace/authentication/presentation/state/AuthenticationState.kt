package enp.oneroot.farmerMarketplace.authentication.presentation.state

import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth

data class AuthenticationState (
	val loading: Boolean = false,
	val auth: Auth = Auth(),
	val state: Int = 0,
	val success: Boolean = false,
	val error: String? = null
)