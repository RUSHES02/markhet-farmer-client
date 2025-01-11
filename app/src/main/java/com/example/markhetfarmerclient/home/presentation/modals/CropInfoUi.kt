package com.example.markhetfarmerclient.home.presentation.modals

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.home.domain.modal.CropProfileStatus

data class CropInfoUi(
	val cropProfileStatus: CropProfileStatus,
	val readyToHarvest: Boolean = false,
	val cropType: CropTypes,
	val nextHarvestDate: String,
	val cropId: String,
	val daysLeftToHarvest: Long,
	val generalHarvestCycle: Long?
)
