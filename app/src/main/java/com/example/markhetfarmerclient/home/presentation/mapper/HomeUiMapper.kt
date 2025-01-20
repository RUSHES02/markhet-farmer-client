package com.example.markhetfarmerclient.home.presentation.mapper

import android.content.Context
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.utils.DateCalculator
import com.example.markhetfarmerclient.home.domain.modal.Price
import com.example.markhetfarmerclient.core.presentation.modal.BuyerOverviewUI

fun Price.toBuyerOverUi(context: Context): BuyerOverviewUI {
	fun extractName(): String {
		return buyer.name?.split(" ")[0] ?: "--"
	}
	
	fun setPrice(): String {
		val unitMap = mapOf(
			CropTypes.TENDER_COCONUT to "nut",
			CropTypes.DRY_COCONUT to "kg",
			CropTypes.TURMERIC to "kg",
			CropTypes.BANANA to "kg"
		)
		return "₹ $price/${unitMap[cropType]}"
	}
	
	fun setLastUpdated(context: Context): String {
		val days = DateCalculator.daysBefore(updatedAt)
		return context.getString(R.string.updated_days_ago, days)
	}
	return BuyerOverviewUI(
		name = extractName(),
		isBuyerVerified = buyer.isVerified,
		price = setPrice(),
		lastUpdated = setLastUpdated(context),
		taluk = buyer.taluk ?: "",
		buyerId = buyer.buyerId,
		priceId = id,
		mobileNumber = buyer.mobileNumber,
		cropTypes = cropType
	)
}

