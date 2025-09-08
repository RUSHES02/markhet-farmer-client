package enp.oneroot.farmerMarketplace.calls.data.remote.mapper

import enp.oneroot.farmerMarketplace.calls.data.remote.dto.CallDto
import enp.oneroot.farmerMarketplace.calls.data.remote.dto.CallUserDto
import enp.oneroot.farmerMarketplace.calls.data.remote.dto.DailyPriceDto
import enp.oneroot.farmerMarketplace.calls.domain.modal.Call
import enp.oneroot.farmerMarketplace.calls.domain.modal.CallType
import enp.oneroot.farmerMarketplace.calls.domain.modal.Caller
import enp.oneroot.farmerMarketplace.calls.domain.modal.DailyPrice
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.MaizeDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.SunflowerDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toBanana
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toDryCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTenderCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTurmeric
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import kotlin.to

fun CallDto.toCall(): Call {
	
	fun getCallType(): CallType {
		return if (to?.identity.equals("FARMER")){
			if (duration != null) CallType.RECEIVED
			else CallType.MISSED
		} else CallType.DIALED
	}
	
	fun getCropType(): CropTypes {
		return when(crop) {
			is BananaDto -> CropTypes.BANANA
			is DryCoconutDto -> CropTypes.DRY_COCONUT
			is TenderCoconutDto -> CropTypes.TENDER_COCONUT
			is TurmericDto -> CropTypes.TURMERIC
            is MaizeDto -> CropTypes.MAIZE
            is SunflowerDto -> CropTypes.SUNFLOWER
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
		cropId = crop?.id ?: "",
		cropType = getCropType(),
		answered = answered == true,
		callId = uuid,
		createdAt = createdAt,
		endStamp = endStamp,
		duration = duration,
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
			else -> null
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
		cropType = CropHelper.getCropType(cropName),
		cropVariety = cropVariety,
		id = id,
		price = price
	)
}

