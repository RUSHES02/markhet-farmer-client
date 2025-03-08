package enp.oneroot.farmerMarketplace.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class BuyerDto(
    val createdAt: String,
    val cropNames: List<String> = emptyList<String>(),
    val deviceId: String? = null,
    val district: String? = null,
    val fcmToken: String? = null,
    val id: String,
    val identity: String? = null,
    val isVerified: Boolean = false,
    val knownLanguages: List<String> = emptyList<String>(),
    val language: String? = null,
    val mobileNumber: String? = null,
    val name: String? = null,
    val pincode: String? = null,
    val preferredPaymentModes: List<String> = emptyList<String>(),
    val taluk: String? = null,
    val updatedAt: String? = null,
    val village: String? = null,
    val dailyPrices: List<PricesDto>? = emptyList<PricesDto>(),
    val meta: List<MetaTagsDto>? = emptyList<MetaTagsDto>(),
)