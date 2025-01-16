package com.example.markhetfarmerclient.core.presentation.modal

import com.example.markhetfarmerclient.core.domain.CropTypes

data class BuyerOverviewUI(
	val name: String,
	val isBuyerVerified: Boolean = false,
	val price: String,
	val lastUpdated: String,
	val taluk: String = "",
	val cropId: String? = null,
	val buyerId: String,
	val priceId: String? = null,
	val mobileNumber: String? = null,
	val cropTypes: CropTypes
)