package enp.oneroot.farmerMarketplace.home.presentation.modals

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.home.domain.modal.CropProfileStatus

data class CropInfoUi(
	val cropProfileStatus: CropProfileStatus,
	val readyToHarvest: Boolean = false,
	val cropType: CropTypes,
	val nextHarvestDate: String,
	val cropId: String,
	val daysLeftToHarvest: Long,
	val generalHarvestCycle: Long? = null
)
