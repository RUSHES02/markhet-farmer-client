package com.example.markhetfarmerclient.home.data.remote.mapper

import com.example.markhetfarmerclient.core.presentation.utils.CropHelper.Companion.getCropType
import com.example.markhetfarmerclient.home.data.remote.dto.BuyerDto
import com.example.markhetfarmerclient.home.data.remote.dto.PricesDto
import com.example.markhetfarmerclient.home.domain.modal.Buyer
import com.example.markhetfarmerclient.home.domain.modal.Price


fun PricesDto.toPrice(): Price {
	return Price(
		cropType = getCropType(cropName),
		cropVariety = cropVariety,
		id = id,
		price = price,
		updatedAt = updatedAt,
		buyer = user.toBuyer(),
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
		village = village
	)
}