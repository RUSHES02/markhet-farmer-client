package com.example.markhetfarmerclient.crops.domain.modal

data class DryCoconut(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	val generalHarvestCycleInDays: Int? = null,
	val images: List<String> = emptyList<String>(),
	val isHarvested: Boolean = false,
	val isOnTree: Boolean = false,
	val isVerified: Boolean = false,
	val isWithHusk: Boolean = false,
	val isWithSemiHusk: Boolean = false,
	val numberOfNutsAvailable: Int? = null,
	val numberOfTrees: Int? = null,
	val nextHarvestDate: String? = "",
): SuperCrop()
