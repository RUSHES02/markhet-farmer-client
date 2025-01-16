package com.example.markhetfarmerclient.home.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes

data class Price(
	val cropType: CropTypes,
	val cropVariety: String,
	val id: String = "",
	val price: Double,
	val updatedAt: String = "",
	val buyer: Buyer
)
