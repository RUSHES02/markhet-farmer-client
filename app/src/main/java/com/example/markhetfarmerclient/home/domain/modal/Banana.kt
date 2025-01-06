package com.example.markhetfarmerclient.home.domain.modal

data class Banana(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	val cutCount: Int? = null,
	val cutType: String? = null,
	val generalHarvestCycleInDays: Int? = null,
	val isVerified: Boolean = false,
	val numberOfTrees: Int? = null,
	val numberOfTreesRTH: Int? = null,
	val readyToHarvestDate: String? = null,
	val tarShape: String? = null,
	val tarWeight: Double? = null,
	val infoTags: List<String>? = emptyList<String>(),
): Crop()