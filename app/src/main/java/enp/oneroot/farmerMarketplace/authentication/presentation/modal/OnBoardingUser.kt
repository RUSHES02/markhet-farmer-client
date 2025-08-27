package enp.oneroot.farmerMarketplace.authentication.presentation.modal

import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import java.io.File

data class OnBoardingUser(
	val deviceId: String = "",
	val state: String = "",
	val district: String = "",
	val fcmToken: String = "",
	val identity: String = "",
	val language: String = "",
	val mobileNumber: String = "",
	val name: String = "",
	val otp: String = "",
	val taluk: String = "",
	val village: String = "",
	val pincode: String = "",
	var farmId: String = "",
	val crops: List<String> = emptyList<String>(),
	val extraCrops: List<String> = emptyList<String>(),
	val coordinates: Coordinates = Coordinates(),
	val profileImage: File? = null,
)
