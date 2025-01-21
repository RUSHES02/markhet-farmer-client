package enp.oneroot.farmerMarketplace.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class SendOtpRequest(
	val mobileNumber: String,
	val template: String = "MarkhetFarmer",
)