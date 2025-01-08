package com.example.markhetfarmerclient.crops.domain.modal

abstract class SuperCrop{
	abstract val cropId: String
	abstract val variety: String?
	abstract val isReadyToHarvest: Boolean
}
//
//fun Crop.toCropOverviewUi(): CropOverviewUi {
//	if (this is CropTransformer) {
//		return this.toCropOverviewUi()
//	} else {
//		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
//	}
//}
//
//fun Crop.toCropHolderUi(): FarmOptHolderUi {
//	if (this is CropTransformer) {
//		return this.toCropHolderUi()
//	} else {
//		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
//	}
//}
