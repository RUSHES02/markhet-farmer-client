package com.example.markhetfarmerclient.home.domain.modal

import com.example.markhetbuyerclient.home.domain.modal.Coordinates

data class Farmer(
	val farmId: String,
	val coordinates: Coordinates,
	val village: String = "",
	val taluk: String = "",
	val district: String = "",
	val pincode: String = "",
	val isFarmVerified: Boolean = false,
	val farmerId: String,
	val isFarmerVerified: Boolean = false,
	val language: String? = null,
	val farmerName: String = "",
)
