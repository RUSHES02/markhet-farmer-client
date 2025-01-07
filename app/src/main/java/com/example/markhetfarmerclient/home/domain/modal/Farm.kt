package com.example.markhetfarmerclient.home.domain.modal

import com.example.markhetfarmerclient.crops.domain.modal.Crop

data class Farm(
	val coordinates: Coordinates,
	val district: String = "",
	val farmId: String,
	val isVerified: Boolean = false,
	val taluk: String = "",
	val village: String = "",
	val crops: List<Crop> = emptyList<Crop>()
)
