package com.example.markhetfarmerclient.home.domain.modal

data class Farm(
	val coordinates: Coordinates,
	val district: String = "",
	val farmId: String,
	val isVerified: Boolean = false,
	val taluk: String = "",
	val village: String = "",
)
