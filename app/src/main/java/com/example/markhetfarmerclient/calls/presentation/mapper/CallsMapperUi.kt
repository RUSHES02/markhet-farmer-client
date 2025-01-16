package com.example.markhetfarmerclient.calls.presentation.mapper

import android.content.Context
import com.example.markhetfarmerclient.calls.domain.modal.Call
import com.example.markhetfarmerclient.calls.domain.modal.CallType
import com.example.markhetfarmerclient.calls.presentation.modals.CallHolderUi
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.utils.DateCalculator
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

fun Call.toCallHolderUi(context: Context): CallHolderUi {
	val variety = crop?.variety
	val dailyPrice = buyer.dailyPrices.find { it.cropVariety == variety }
	fun extractName(): String {
		return buyer.name?.split(" ")[0] ?: "--"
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

	fun parseToLocalDate(): LocalDate? {
		return try {
			val zonedDateTime = ZonedDateTime.parse(createdAt)
			zonedDateTime.toLocalDate()
		} catch (e: Exception) {
			null
		}
	}
	fun getPrice(): String {
		val unitMap = mapOf(
			CropTypes.TENDER_COCONUT to "nut",
			CropTypes.DRY_COCONUT to "kg",
			CropTypes.TURMERIC to "kg",
			CropTypes.BANANA to "kg"
		)
		
		val price = dailyPrice?.price
		return if (price == null) "₹ $price/${unitMap[cropType]}"
		else ""
	}
	fun setLastUpdated(): String {
		return if (dailyPrice != null) {
			val days = DateCalculator.daysBefore(dailyPrice.updatedAt)
			"Updated $days days ago"
		} else ""
	}
	return CallHolderUi(
		name = extractName(),
		taluk = buyer.taluk,
		distance = "$distance km",
		callType = callType,
		date = parseToLocalDate(),
		timeStamp = getTimestamp(),
		cropId = cropId,
		cropType = cropType,
		buyerId = buyer.id,
		price = getPrice(),
		lastUpdated = setLastUpdated()
	)
}