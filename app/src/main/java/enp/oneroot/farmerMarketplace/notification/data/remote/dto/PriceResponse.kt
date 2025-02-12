package enp.oneroot.farmerMarketplace.notification.data.remote.dto

import enp.oneroot.farmerMarketplace.home.data.remote.dto.PricesDto
import kotlinx.serialization.Serializable

@Serializable
data class PriceResponse(
	val status: Int,
	val message: String,
	val data: PricesDto
)
