package enp.oneroot.farmerMarketplace.crops.data.remote.dto

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.CoordinatesDto
import enp.oneroot.farmerMarketplace.home.data.remote.dto.MetaTagsDto
import kotlinx.serialization.Serializable

@Serializable
sealed class CropDto {
	abstract val id: String
	abstract val isVerified: Boolean?
	abstract val isReadyToHarvest: Boolean?
	abstract val nextHarvestDate: String?
	abstract val score: Int?
	abstract val meta: List<MetaTagsDto>
	abstract val isPremium: Boolean?
	abstract val measure: String?
	abstract val price: Int?
	abstract  val quantity: Float?
	abstract val cropCoordinates: CoordinatesDto?
	abstract val cropStatus: String?
	abstract val createdAt: String?
	abstract val images: List<String>?
	abstract val cropName: String
	abstract val otherVarietySelected: Boolean?
	abstract val otherVarietyName: String?
}
