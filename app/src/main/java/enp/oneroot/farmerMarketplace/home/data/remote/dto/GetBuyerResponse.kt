package enp.oneroot.farmerMarketplace.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetBuyerResponse(
	val message: String? = null,
	val status: Int? = 0,
	val data: List<BuyerDto>
)