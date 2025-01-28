package enp.oneroot.farmerMarketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    val message: String,
    val status: Int,
    val data: AuthUserDto
)