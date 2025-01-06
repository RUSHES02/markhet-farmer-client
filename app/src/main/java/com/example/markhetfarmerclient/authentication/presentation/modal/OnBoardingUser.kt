package com.example.markhetfarmerclient.authentication.presentation.modal

import com.example.markhetfarmerclient.home.domain.modal.Coordinates

data class OnBoardingUser(
	val deviceId: String = "",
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
	val farmId: String = "",
	val crops: List<String> = emptyList<String>(),
	val extraCrops: List<String> = emptyList<String>(),
	val coordinates: Coordinates = Coordinates(),
)
