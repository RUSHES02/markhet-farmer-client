package com.example.markhetfarmerclient.core.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes

data class Farmer(
	val farmerId: String? = "",
	val isVerified: Boolean = false,
	val language: String? = "",
	val mobileNumber: String? = "",
	val identity: String = "FARMER",
	val name: String? = "",
	val pincode: String? = "",
	val taluk: String? = "",
	val village: String? = "",
	val district: String?= "",
	val farmId: String? = "",
	val crops: List<CropTypes> = emptyList<CropTypes>(),
	val extraCrops: List<String> = emptyList<String>(),
)