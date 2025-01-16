package com.example.markhetfarmerclient.calls.data.remote.mapper

import com.example.markhetfarmerclient.calls.data.remote.dto.CallDto
import com.example.markhetfarmerclient.calls.data.remote.dto.CallUserDto
import com.example.markhetfarmerclient.calls.data.remote.dto.DailyPriceDto
import com.example.markhetfarmerclient.calls.domain.modal.Call
import com.example.markhetfarmerclient.calls.domain.modal.CallType
import com.example.markhetfarmerclient.calls.domain.modal.Caller
import com.example.markhetfarmerclient.calls.domain.modal.DailyPrice
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.crops.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.crops.data.remote.mapper.toBanana
import com.example.markhetfarmerclient.crops.data.remote.mapper.toDryCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTenderCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTurmeric

fun CallDto.toCall(): Call {
	
	fun getCallType(): CallType {
		return if(answered == true){
			if (to?.identity.equals("FARMER")) CallType.DIALED
			else CallType.RECEIVED
		}else CallType.MISSED
	}
	
	fun getCropType(): CropTypes {
		return when(crop) {
			is BananaDto -> CropTypes.BANANA
			is DryCoconutDto -> CropTypes.DRY_COCONUT
			is TenderCoconutDto -> CropTypes.TENDER_COCONUT
			is TurmericDto -> CropTypes.TURMERIC
			null -> CropTypes.TENDER_COCONUT
		}
	}
	
	fun getBuyer(): Caller {
		return if (to?.identity.equals("FARMER")) from!!.toCaller()
		else to!!.toCaller()
	}
	fun getFarmer(): Caller {
		return if (to?.identity.equals("FARMER")) to!!.toCaller()
		else to!!.toCaller()
	}
	
	return Call(
		buyer = getBuyer(),
		farmer = getFarmer(),
		cropId = crop.id!!,
		cropType = getCropType(),
		answered = answered == true,
		callId = callId,
		createdAt = createdAt,
		endStamp = endStamp,
		id = id,
		callType = getCallType(),
		crop = when(crop){
			is TenderCoconutDto -> {
				crop.toTenderCoconut()
			}
			is DryCoconutDto -> {
				crop.toDryCoconut()
			}
			
			is TurmericDto -> {
				crop.toTurmeric()
			}
			is BananaDto -> {
				crop.toBanana()
			}
		}
	)
}

fun CallUserDto.toCaller(): Caller {
	return Caller(
		createdAt = createdAt ?: "",
		dailyPrices = dailyPrices.map { it.toDailyPrice() },
		id = id ?: "",
		identity = identity ?: "",
		name = name,
		taluk = taluk ?: ""
	)
}

fun DailyPriceDto.toDailyPrice(): DailyPrice {
	return DailyPrice(
		updatedAt = updatedAt,
		cropType = CropTypes.valueOf(cropName),
		cropVariety = cropVariety,
		id = id,
		price = price
	)
}

