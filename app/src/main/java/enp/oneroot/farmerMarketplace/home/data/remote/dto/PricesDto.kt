package enp.oneroot.farmerMarketplace.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PricesDto(
    val createdAt: String? = null,
    val cropName: String? = null,
    val cropVariety: String? = null,
    val id: String? = null,
    val price: Double? = null,
    val updatedAt: String? = null,
)