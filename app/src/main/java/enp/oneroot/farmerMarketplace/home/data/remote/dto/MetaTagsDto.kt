package enp.oneroot.farmerMarketplace.home.data.remote.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class MetaTagsDto(
	val key: String,
	val value: JsonElement
)