package com.example.markhetfarmerclient.core.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes

data class Farmer(
	val id: String? = "",
	val isVerified: Boolean = false,
	val language: String? = "",
	val mobileNumber: String? = "",
	val name: String? = "",
	val pincode: String? = "",
	val taluk: String? = "",
	val village: String? = "",
	val district: String?= "",
	val crops: CropTypes = CropTypes.TENDER_COCONUT,
)