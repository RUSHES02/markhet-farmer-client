package enp.oneroot.farmerMarketplace.authentication.domain.modal

import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates

data class Farm(
	val coordinates: Coordinates,
	val district: String = "",
	val farmId: String,
	val isVerified: Boolean = false,
	val taluk: String = "",
	val village: String = "",
	val superCrops: List<SuperCrop> = emptyList<SuperCrop>()
)
