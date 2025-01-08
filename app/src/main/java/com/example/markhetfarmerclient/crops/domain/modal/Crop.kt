package com.example.markhetfarmerclient.crops.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes

data class Crop(
	val cropId: String,
	val cropType: CropTypes,
	val farmId: String,
)
