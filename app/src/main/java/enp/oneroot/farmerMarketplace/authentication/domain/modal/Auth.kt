package enp.oneroot.farmerMarketplace.authentication.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer

data class Auth(
	val accessToken: String? = "",
	val message: String = "",
	val refreshToken: String? = "",
	val status: Int = 0,
	val farmer: Farmer = Farmer()
)
