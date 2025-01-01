package com.example.markhetfarmerclient.home.domain.modal

import com.example.markhetfarmerclient.core.presentation.mapper.CropTransformer
import com.example.markhetfarmerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetfarmerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetfarmerclient.home.presentation.modals.MapMarkerUi

sealed class Crop{
	abstract val cropId: String
	abstract val farmer: Farmer
	abstract val variety: String?
	abstract val isReadyToHarvest: Boolean
	abstract val score: Int
	abstract val distance: Double
	
	abstract fun setDistance(distance: Double): Crop
	abstract fun setScore(): Crop
}

fun Crop.toCropOverviewUi(): CropOverviewUi {
	if (this is CropTransformer) {
		return this.toCropOverviewUi()
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}

fun Crop.toCropHolderUi(): FarmOptHolderUi {
	if (this is CropTransformer) {
		return this.toCropHolderUi()
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}

fun Crop.toMapMarkerUi(): MapMarkerUi {
	if (this is CropTransformer) {
		return this.toMapMarkerUi()
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}