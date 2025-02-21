package enp.oneroot.farmerMarketplace.home.data.remote.mapper

import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropType
import enp.oneroot.farmerMarketplace.home.data.remote.dto.BuyerDto
import enp.oneroot.farmerMarketplace.home.data.remote.dto.PricesDto
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer
import enp.oneroot.farmerMarketplace.home.domain.modal.Price


fun PricesDto.toPrice(): Price {
	return Price(
		cropType = getCropType(cropName),
		cropVariety = cropVariety,
		id = id,
		price = price,
		updatedAt = updatedAt,
	)
}

fun BuyerDto.toBuyer(): Buyer {
	return Buyer(
		district = district,
		buyerId = id,
		isVerified = isVerified == true,
		language = language,
		mobileNumber = mobileNumber,
		name = name,
		pincode = pincode,
		taluk = taluk,
		village = village,
		cropType = getCropType(cropNames[0]),
		dailyPrices = dailyPrices?.map { it.toPrice() } ?: emptyList()
	)
}