package com.oneroot.markhetbuyerclient.calls.data.remote.mapper

import com.oneroot.markhetbuyerclient.calls.data.remote.dto.CallDto
import com.oneroot.markhetbuyerclient.calls.data.remote.dto.CallUserDto
import com.oneroot.markhetbuyerclient.calls.domain.modal.Call
import com.oneroot.markhetbuyerclient.calls.domain.modal.CallType
import com.oneroot.markhetbuyerclient.calls.domain.modal.Caller
import com.oneroot.markhetbuyerclient.core.domain.CropTypes
import com.oneroot.markhetbuyerclient.home.data.remote.dto.BananaDto
import com.oneroot.markhetbuyerclient.home.data.remote.dto.DryCoconutDto
import com.oneroot.markhetbuyerclient.home.data.remote.dto.TenderCoconutDto
import com.oneroot.markhetbuyerclient.home.data.remote.dto.TurmericDto
import com.oneroot.markhetbuyerclient.home.data.remote.mapper.toBanana
import com.oneroot.markhetbuyerclient.home.data.remote.mapper.toCoordinates
import com.oneroot.markhetbuyerclient.home.data.remote.mapper.toDryCoconut
import com.oneroot.markhetbuyerclient.home.data.remote.mapper.toTenderCoconut
import com.oneroot.markhetbuyerclient.home.data.remote.mapper.toTurmeric
import com.oneroot.markhetbuyerclient.home.domain.modal.Crop

fun CallDto.toCall(): Call<out Crop> {
	
	fun getCallType(): CallType {
		return if(answered == true){
			if (to?.identity.equals("BUYER")) CallType.DIALED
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
	return Call(
		from = from!!.toCaller(),
		to = to!!.toCaller(),
		cropId = crop!!.id,
		cropType = getCropType(),
		farmCoords = crop.farm!!.coordinates.toCoordinates(),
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
		dailyPrices = dailyPrices,
		id = id ?: "",
		identity = identity ?: "",
		name = name,
		village = village ?: ""
	)
}

