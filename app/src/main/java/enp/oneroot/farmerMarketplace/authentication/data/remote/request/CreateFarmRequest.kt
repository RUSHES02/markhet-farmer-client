package enp.oneroot.farmerMarketplace.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateFarmRequest(
    val coordinates: CoordinatesRequest,
    val district: String,
    val taluk: String,
    val village: String,
)