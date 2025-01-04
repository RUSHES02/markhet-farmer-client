package com.example.markhetfarmerclient.bookings.domain.modal

enum class CropProfileStatus {
	RTH,
	FILL_FORM,
	GET_BUYERS
}

fun getStatus(status: String): CropProfileStatus {
	return when(status.uppercase()){
		"RTH" -> CropProfileStatus.RTH
		"FILL FORM" -> CropProfileStatus.FILL_FORM
		"GET BUYERS" -> CropProfileStatus.GET_BUYERS
		else -> CropProfileStatus.RTH
	}
}

fun getStatusName(status: CropProfileStatus): String {
	return when(status){
		CropProfileStatus.RTH -> "RTH"
		CropProfileStatus.FILL_FORM -> "FILL FORM"
		CropProfileStatus.GET_BUYERS -> "GET BUYERS"
	}
}