package enp.oneroot.farmerMarketplace.authentication.domain.modal

data class RefreshToken(
	val accessToken: String,
	val refreshToken: String
)