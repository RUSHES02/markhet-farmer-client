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
	override val nextHarvestDate: String? = null,
	override val variety: String? = null,
	override val distance: Double = 0.0,
	override val score: Int = 0,
	override val isVerified: Boolean = false,
	override val isPremium: Boolean?,
	override val measure: String?,
	override val price: Int?,
	override val quantity: Int?,
	override val cropReportedType: CropReportedType? = null,
	override val cropCoordinates: Coordinates? = null,
	override val createdAt: String?,
	override val images: List<String> = emptyList(),
	override val infoTags: List<String> = emptyList(),
	override val cropType: CropTypes,

	val hasSpots: Boolean? = null,
	val isImageVarified: Boolean? = null,
	val ageOfTree: Float? = null,
	val chutePercentage: Float? = null,
	val generalHarvestCycleInDays: Int? = null,
	val heightOfTree: Float? = null,
	val lastHarvestDate: String? = null,
	val numberOfNuts: Int? = null,
	val numberOfTrees: Int? = null,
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