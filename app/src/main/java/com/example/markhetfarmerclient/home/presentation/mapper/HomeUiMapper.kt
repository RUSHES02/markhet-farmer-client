package com.example.markhetfarmerclient.home.presentation.mapper

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.utils.DateCalculator
import com.example.markhetfarmerclient.home.domain.modal.Price
import com.example.markhetfarmerclient.core.presentation.modal.BuyerOverviewUI

fun Price.toBuyerOverUi(): BuyerOverviewUI {
	fun extractName(): String {
		return buyer.name?.split(" ")[0] ?: "--"
	}
	
	fun setPrice(): String {
		val unitMap = mapOf(
			CropTypes.TENDER_COCONUT to "nut",
			CropTypes.DRY_COCONUT to "nut",
			CropTypes.TURMERIC to "kg",
			CropTypes.BANANA to "kg"
		)
		return "₹ $price/${unitMap[cropType]}"
	}
	
	fun setLastUpdated(): String {
		val days = DateCalculator.daysBefore(updatedAt)
		return "Updated $days days ago"
	}
	return BuyerOverviewUI(
		name = extractName(),
		isBuyerVerified = buyer.isVerified,
		price = setPrice(),
		lastUpdated = setLastUpdated(),
		taluk = buyer.taluk ?: "",
		buyerId = buyer.buyerId,
		priceId = id,
		mobileNumber = buyer.mobileNumber,
		cropTypes = cropType
	)
}

