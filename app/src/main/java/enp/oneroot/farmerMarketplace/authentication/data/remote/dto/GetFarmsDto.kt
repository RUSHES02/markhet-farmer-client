package enp.oneroot.farmerMarketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetFarmsDto(
	val data: List<FarmDto>,
	val message: String,
	val status: Int
)
