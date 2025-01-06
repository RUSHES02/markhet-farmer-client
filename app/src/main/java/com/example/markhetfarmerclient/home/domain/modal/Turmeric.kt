package com.example.markhetfarmerclient.home.domain.modal

import com.example.markhetfarmerclient.core.presentation.mapper.CropTransformer
import com.example.markhetfarmerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetfarmerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetfarmerclient.home.presentation.modals.MapMarkerUi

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
	val readyToHarvestDate: String? = null,
	val infoTags: List<String>? = emptyList<String>(),
): Crop()
