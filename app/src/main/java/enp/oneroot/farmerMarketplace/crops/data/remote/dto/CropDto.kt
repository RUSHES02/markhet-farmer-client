package enp.oneroot.farmerMarketplace.crops.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
sealed class CropDto {
	abstract val id: String?
	abstract val isReadyToHarvest: Boolean?
}
