package enp.oneroot.farmerMarketplace.crops.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class HarvestHistoryRequest(
    val cropId: String,
    val cropName: String,
    val status: String
)