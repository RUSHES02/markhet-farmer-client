package enp.oneroot.farmerMarketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CoordinatesDto(
    val coordinates: List<Double>,
    val type: String
)