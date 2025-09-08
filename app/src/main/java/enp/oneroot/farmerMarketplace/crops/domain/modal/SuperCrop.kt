package enp.oneroot.farmerMarketplace.crops.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.crops.domain.CropTransformer
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.home.presentation.modals.CropInfoUi

abstract class SuperCrop{
	abstract val cropId: String
	abstract val variety: String?
	abstract val cropType: CropTypes
	abstract val isReadyToHarvest: Boolean
	abstract val nextHarvestDate: String?
	abstract val score: Int
	abstract val distance: Double
	abstract val isVerified: Boolean
	abstract val isPremium: Boolean?
	abstract val measure: String?
	abstract val price: Int?
	abstract val quantity: Float?
	abstract val cropReportedType: CropReportedType?
	abstract val cropCoordinates: Coordinates?
	abstract val createdAt: String?
	abstract val images: List<String>
	abstract val infoTags: List<String>
	abstract val otherVarietySelected: Boolean?
	abstract val otherVarietyName: String?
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
