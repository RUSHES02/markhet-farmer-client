package com.example.markhetfarmerclient.crops.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.utils.DateCalculator
import com.example.markhetfarmerclient.crops.domain.CropTransformer
import com.example.markhetfarmerclient.home.domain.modal.CropProfileStatus
import com.example.markhetfarmerclient.home.domain.util.ProgressCheck
import com.example.markhetfarmerclient.home.presentation.modals.CropInfoUi

data class TenderCoconut(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	override val cropType: CropTypes = CropTypes.TENDER_COCONUT,
	val ageOfTree: Int? = null,
	val chutePercentage: Int? = null,
	val generalHarvestCycleInDays: Int?,
	val heightOfTree: Int? = null,
	val images: List<String>? = emptyList<String>(),
	val isCropVerified: Boolean = false,
	val lastHarvestDate: String? = null,
	val nextHarvestDate: String? = null,
	val numberOfNuts: Int? = null,
	val numberOfTrees: Int? = null,
	val price: Float? = null,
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