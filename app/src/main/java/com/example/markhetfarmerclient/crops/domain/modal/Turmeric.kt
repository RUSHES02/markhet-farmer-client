package com.example.markhetfarmerclient.crops.domain.modal

data class Turmeric(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	val bulbQuantity: Double? = null,
	val fingerQuantity: Double? = null,
	val totalQuantity: Double? = null,
	val images: List<String>? = null,
	val polishType: String? = null,
	val turmericType: String? = null,
	val region: String? = null,
	val isVerified: Boolean = false,
	val generalHarvestCycleInDays: Int? = null,
	val nextHarvestDate: String? = null,
): SuperCrop()
