package com.example.markhetfarmerclient.crops.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.crops.domain.CropTransformer
import com.example.markhetfarmerclient.home.presentation.modals.CropInfoUi

abstract class SuperCrop{
	abstract val cropId: String
	abstract val variety: String?
	abstract val cropType: CropTypes
	abstract val isReadyToHarvest: Boolean
}

fun SuperCrop.toCropInfoUi(): CropInfoUi {
	if (this is CropTransformer) {
		return this.toCropInfoUi()
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}

//
//fun Crop.toCropHolderUi(): FarmOptHolderUi {
//	if (this is CropTransformer) {
//		return this.toCropHolderUi()
//	} else {
//		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
//	}
//}
