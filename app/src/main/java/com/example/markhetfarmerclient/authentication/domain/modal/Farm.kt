package com.example.markhetfarmerclient.authentication.domain.modal

import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.home.domain.modal.Coordinates

data class Farm(
	val coordinates: Coordinates,
	val district: String = "",
	val farmId: String,
	val isVerified: Boolean = false,
	val taluk: String = "",
	val village: String = "",
	val superCrops: List<SuperCrop> = emptyList<SuperCrop>()
)
