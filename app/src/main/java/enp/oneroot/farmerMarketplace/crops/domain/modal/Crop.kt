package enp.oneroot.farmerMarketplace.crops.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates

data class Crop(
	val cropId: String? = null,
	val cropType: CropTypes = CropTypes.TENDER_COCONUT,
	val farmId: String? = null,
	val isReadyToHarvest: Boolean? = null,
	val nextHarvestDate: String? = null,
	val variety: String? = null,
	val score: Int = 0,
	val distance: Double = 0.0,
	val isVerified: Boolean = true,
	val isPremium: Boolean = false,
	val measure: String? = null,
	val price: Int? = null,
	val quantity: Float? = null,
	val cropCoordinates: Coordinates? = null,
	val createdAt: String? = null,
	val profileImage: String? = null,
	val images: List<String> = emptyList<String>(),
)
