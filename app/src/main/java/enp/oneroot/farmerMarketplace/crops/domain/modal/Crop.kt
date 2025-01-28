package enp.oneroot.farmerMarketplace.crops.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes

data class Crop(
	val cropId: String? = null,
	val cropType: CropTypes? = null,
	val farmId: String? = null,
	val isReadyToHarvest: Boolean? = null
)
