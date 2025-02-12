package enp.oneroot.farmerMarketplace.notification.data.remote.dto

import enp.oneroot.farmerMarketplace.home.data.remote.dto.BuyerDto
import kotlinx.serialization.Serializable

@Serializable
data class BuyerResponse(
	val status: Int,
	val message: String,
	val data: BuyerDto
)
