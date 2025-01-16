package com.example.markhetfarmerclient.calls.presentation.modals

import com.example.markhetfarmerclient.calls.domain.modal.CallType
import com.example.markhetfarmerclient.core.domain.CropTypes
import java.time.LocalDate

data class CallHolderUi(
	val name: String,
	val taluk: String = "",
	val distance: String = "",
	val callType: CallType,
	val timeStamp: String,
	val date: LocalDate?,
	val cropId: String,
	val cropType: CropTypes,
	val buyerId: String,
	val price: String,
	val lastUpdated: String,
)