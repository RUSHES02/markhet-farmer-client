package enp.oneroot.farmerMarketplace.crops.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.crops.domain.CropTransformer
import enp.oneroot.farmerMarketplace.home.presentation.modals.CropInfoUi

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
