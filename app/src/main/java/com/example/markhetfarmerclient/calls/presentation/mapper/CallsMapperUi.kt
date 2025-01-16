package com.example.markhetfarmerclient.calls.presentation.mapper

import android.content.Context
import com.example.markhetfarmerclient.calls.domain.modal.Call
import com.example.markhetfarmerclient.calls.domain.modal.CallType
import com.example.markhetfarmerclient.calls.presentation.modals.CallHolderUi
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.ZonedDateTime
import java.util.Locale
import java.util.TimeZone

fun Call<SuperCrop>.toCallHolderUi(context: Context): CallHolderUi {
	fun extractName(): String {
		return when(callType){
			CallType.MISSED -> from.name?.split(" ")[0] ?: "--"
			CallType.DIALED -> to.name?.split(" ")[0] ?: "--"
			CallType.RECEIVED -> from.name?.split(" ")[0] ?: "--"
		}
	}
	fun getQty(): String {
		return when(crop){
			is Banana -> {
				if (crop.numberOfTreesRTH != null) "${crop.numberOfTreesRTH} " + "Plants"
				else "--"
			}
			is DryCoconut -> {
				if (crop.isHarvested) "${crop.numberOfNutsAvailable} "+ "Nuts"
				else if (crop.numberOfTrees != null) "${crop.numberOfTrees} " + "Trees"
				else "--"
			}
			is TenderCoconut -> {
				if (crop.numberOfTrees != null) {
					"${crop.numberOfTrees} " + "Trees"
				} else if (crop.numberOfNuts != null) {
					"${crop.numberOfNuts} " + "Nuts"
				} else {
					"----"
				}
			}
			is Turmeric -> {
				when {
					crop.totalQuantity == null -> "----"
					(crop.totalQuantity < 0.0) -> "${crop.totalQuantity * 100} Kg"
					crop.totalQuantity in 0.0..10.0 -> "${crop.totalQuantity * 100} Quintal"
					crop.totalQuantity > 10 -> "${crop.totalQuantity / 10} Tonne"
					else -> "--"
				}
			}
			null -> "--"
			else -> ""
		}
	}
	fun getVillage(): String {
		return when(callType){
			CallType.MISSED -> from.village
			CallType.DIALED -> to.village
			CallType.RECEIVED -> from.village
		}
	}
	fun getTimestamp(): String {
		val inputDateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
		inputDateFormat.timeZone = TimeZone.getTimeZone("UTC")
		val outputDateFormat = SimpleDateFormat("h:mm a", Locale.getDefault())
		return try {
			val date = inputDateFormat.parse(createdAt!!) ?: return "Invalid Date"
			outputDateFormat.format(date)
		} catch (e: Exception) {
			"Invalid Date"
		}
	}
	fun getFarmerId(): String {
		return when(callType){
			CallType.MISSED -> from.id
			CallType.DIALED -> to.id
			CallType.RECEIVED -> from.id
		}
	}
	fun parseToLocalDate(): LocalDate? {
		return try {
			val zonedDateTime = ZonedDateTime.parse(createdAt)
			zonedDateTime.toLocalDate()
		} catch (e: Exception) {
			null
		}
	}
	return CallHolderUi(
		name = extractName(),
		qty = getQty(),
		village = getVillage(),
		distance = "$distance km",
		callType = callType,
		date = parseToLocalDate(),
		timeStamp = getTimestamp(),
		cropId = cropId,
		cropType = cropType,
		farmerId = getFarmerId()
	)
}