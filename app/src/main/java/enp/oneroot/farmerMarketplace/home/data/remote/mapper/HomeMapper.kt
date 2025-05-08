package enp.oneroot.farmerMarketplace.home.data.remote.mapper

import android.util.Log
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropType
import enp.oneroot.farmerMarketplace.core.presentation.utils.DistanceCalculator
import enp.oneroot.farmerMarketplace.home.data.remote.dto.BuyerDto
import enp.oneroot.farmerMarketplace.home.data.remote.dto.PricesDto
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.home.domain.modal.Price
import java.time.Instant


fun PricesDto.toPrice(): Price {
	return Price(
		cropType = getCropType(cropName!!),
		cropVariety = cropVariety,
		id = id ?: "",
		price = price,
		updatedAt = updatedAt ?: "",
	)
}
fun BuyerDto.toBuyer(parsedMeta: Map<String, Any?> = emptyMap()): Buyer {
	
	fun setScore(farmerCoordinates: Coordinates, buyerCoordinates: Coordinates): Int{
		val distance = DistanceCalculator.haversine(
			farmerCoordinates = farmerCoordinates,
			buyerCoordinates = buyerCoordinates
		)
		val distanceScore = 100 - (distance / 100 * 100).toInt()
		Log.d("BuyerScore", "DistanceScore: $distanceScore || $distance")
		val priceScore = (dailyPrices?.size ?: 0) * 5
//		val activeScore = if (parsedMeta["isActive"].toString().toBoolean()) 10 else 0
		return (if (distanceScore > 0) distanceScore else 0 ) + priceScore
	}
	
	fun setCoordinates(): Coordinates {
		return Coordinates(
			latitude = parsedMeta["latitude"]?.toString()?.toDoubleOrNull() ?: 0.0,
			longitude = parsedMeta["longitude"]?.toString()?.toDoubleOrNull() ?: 0.0
		)
	}
	
	return Buyer(
		district = district,
		buyerId = id,
		isVerified = isVerified == true,
		isActive = when (parsedMeta["isActive"]?.toString()?.lowercase()) {
			null -> true
			"true" -> true
			else -> false
		},
		language = language,
		mobileNumber = mobileNumber,
		name = name,
		pincode = pincode,
		taluk = taluk,
		village = village,
		cropType = getCropType(cropNames[0]),
//		dailyPrices = dailyPrices?.map { it.toPrice() } ?: emptyList(),
		dailyPrices = dailyPrices
			?.groupBy { it.cropVariety }
			?.mapValues { (_, prices) ->
				prices.maxByOrNull {
					runCatching { Instant.parse(it.updatedAt) }.getOrDefault(Instant.EPOCH)
				}
			}
			?.values
			?.mapNotNull { it?.toPrice() }
			?: emptyList(),
		coordinates = setCoordinates(),
		setScore = { farmerCoordinates, buyerCoordinates ->
			setScore(farmerCoordinates, buyerCoordinates)
		},
	)
}