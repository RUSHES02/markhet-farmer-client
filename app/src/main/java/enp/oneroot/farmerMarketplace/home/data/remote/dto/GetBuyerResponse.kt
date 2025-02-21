package enp.oneroot.farmerMarketplace.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetBuyerResponse(
	val message: String,
	val status: Int,
	val data: List<BuyerDto>
)