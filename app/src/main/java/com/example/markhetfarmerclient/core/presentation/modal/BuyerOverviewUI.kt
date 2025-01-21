package com.example.markhetfarmerclient.core.presentation.modal

import com.example.markhetfarmerclient.core.domain.CropTypes

data class BuyerOverviewUI(
	val name: String,
	val isBuyerVerified: Boolean = false,
	val price: String,
	val subHeading: List<String?>,
	val lastUpdated: String,
	val cropId: String? = null,
	val buyerId: String,
	val priceId: String? = null,
	val cropType: CropTypes
)