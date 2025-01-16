package com.example.markhetfarmerclient.calls.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes

data class DailyPrice(
	val updatedAt: String,
	val cropType: CropTypes,
	val cropVariety: String,
	val id: String,
	val price: Double,
)
