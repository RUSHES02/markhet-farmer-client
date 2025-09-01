package enp.oneroot.farmerMarketplace.crops.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.utils.DateCalculator
import enp.oneroot.farmerMarketplace.crops.domain.CropTransformer
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.home.domain.modal.CropProfileStatus
import enp.oneroot.farmerMarketplace.home.domain.util.ProgressCheck
import enp.oneroot.farmerMarketplace.home.presentation.modals.CropInfoUi

data class TenderCoconut(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	override val cropType: CropTypes = CropTypes.TENDER_COCONUT,

	override val score: Int = 0,
	override val distance: Double = 0.0,
	override val isVerified: Boolean = false,
	override val isPremium: Boolean = false,
	override val measure: String? = null,
	override val price: Int? = null,
	override val quantity: Int? = null,
	override val cropCoordinates: Coordinates? = null,
	override val createdAt: String? = null,
	override val images: List<String> = emptyList(),
	override val nextHarvestDate: String? = null,

	val ageOfTree: Int? = null,
	val chutePercentage: Int? = null,
	val generalHarvestCycleInDays: Int?,
	val heightOfTree: Int? = null,
	val isCropVerified: Boolean = false,
	val lastHarvestDate: String? = null,
	val numberOfNuts: Int? = null,
	val numberOfTrees: Int? = null,
	val hasSpots: Boolean? = null,
	val nutsFromLastHarvest: Int? = null,
): SuperCrop(), CropTransformer{
	override fun toCropInfoUi(): CropInfoUi {
		return CropInfoUi(
			cropProfileStatus = cropProfileStatus(),
			readyToHarvest = isReadyToHarvest,
			cropType = CropTypes.TENDER_COCONUT,
			nextHarvestDate = nextHarvestDate ?: "",
			cropId = cropId,
			daysLeftToHarvest = if (nextHarvestDate.isNullOrEmpty()) 0
			else DateCalculator.daysLeft(nextHarvestDate),
			generalHarvestCycle = generalHarvestCycleInDays?.toLong(),
		)
	}
	
	fun cropProfileStatus(): CropProfileStatus {
		return if (!isReadyToHarvest){
			CropProfileStatus.RTH
		}else if (ProgressCheck.calculateProgress(this) < 1f){
			CropProfileStatus.FILL_FORM
		}else {
			CropProfileStatus.GET_BUYERS
		}
	}
}