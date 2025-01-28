package enp.oneroot.farmerMarketplace.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateFcmTokenRequest(
    val deviceId: String? = null,
    val fcmToken: String
)