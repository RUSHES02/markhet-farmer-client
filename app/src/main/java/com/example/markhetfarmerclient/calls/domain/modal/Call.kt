package com.example.markhetfarmerclient.calls.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.home.domain.modal.Coordinates

data class Call<crop: SuperCrop>(
	val from: Caller = Caller(),
	val to: Caller = Caller(),
	val cropId: String = "",
	val distance: Double = 0.0,
	val cropType: CropTypes = CropTypes.TENDER_COCONUT,
	val farmCoords: Coordinates = Coordinates(0.0, 0.0),
	val answered: Boolean = false,
	val callId: String? = null,
	val createdAt: String? = null,
	val endStamp: String? = null,
	val id: String? = null,
	val callType: CallType = CallType.MISSED,
	val crop: crop? = null
)
