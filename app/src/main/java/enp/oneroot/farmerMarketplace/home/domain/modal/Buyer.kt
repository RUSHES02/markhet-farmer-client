package enp.oneroot.farmerMarketplace.home.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes

data class Buyer(
	val district: String? = null,
	val buyerId: String,
	val isVerified: Boolean = false,
	val isActive: Boolean = true,
	val language: String? = null,
	val mobileNumber: String? = null,
	val name: String? = null,
	val pincode: String? = null,
	val taluk: String? = null,
	val village: String? = null,
	val cropType: CropTypes,
	val dailyPrices: List<Price> = emptyList<Price>(),
	val coordinates: Coordinates,
	val setScore: (Coordinates, Coordinates) -> Int,
	val score: Int = 0
)