package com.example.markhetfarmerclient.crops.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes

data class Crop(
	val cropId: String? = null,
	val cropType: CropTypes? = null,
	val farmId: String? = null,
	val isReadyToHarvest: Boolean? = null
)
