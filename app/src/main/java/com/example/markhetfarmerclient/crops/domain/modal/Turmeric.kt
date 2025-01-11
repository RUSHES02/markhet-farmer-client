package com.example.markhetfarmerclient.crops.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.utils.DateCalculator
import com.example.markhetfarmerclient.crops.domain.CropTransformer
import com.example.markhetfarmerclient.home.domain.modal.CropProfileStatus
import com.example.markhetfarmerclient.home.domain.util.ProgressCheck
import com.example.markhetfarmerclient.home.presentation.modals.CropInfoUi

data class Turmeric(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	override val cropType: CropTypes = CropTypes.TURMERIC,
	val bulbQuantity: Double? = null,
	val fingerQuantity: Double? = null,
	val totalQuantity: Double? = null,
	val images: List<String>? = null,
	val polishType: String? = null,
	val turmericType: String? = null,
	val region: String? = null,
	val isVerified: Boolean = false,
	val generalHarvestCycleInDays: Int,
	val nextHarvestDate: String? = null,
	val price: Float? = null,
): SuperCrop(), CropTransformer {
	override fun toCropInfoUi(): CropInfoUi {
		return CropInfoUi(
			cropProfileStatus = cropProfileStatus(),
			readyToHarvest = isReadyToHarvest,
			cropType = CropTypes.TURMERIC,
			nextHarvestDate = nextHarvestDate ?: "",
			cropId = cropId,
			daysLeftToHarvest = if (nextHarvestDate.isNullOrEmpty()) 0
			else DateCalculator.daysLeft(nextHarvestDate),
			generalHarvestCycle = generalHarvestCycleInDays.toLong(),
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
