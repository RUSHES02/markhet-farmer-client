package enp.oneroot.farmerMarketplace.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class CoordinatesRequest(
    val coordinates: List<Double>,
    val type: String
)