package enp.oneroot.farmerMarketplace.home.presentation.mapper

import android.content.Context
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.utils.DateCalculator
import enp.oneroot.farmerMarketplace.home.domain.modal.Price
import enp.oneroot.farmerMarketplace.core.presentation.modal.BuyerOverviewUI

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
		return if(updatedAt.isBlank()) {
			""
		}else {
			val days = DateCalculator.daysBefore(updatedAt)
			context.getString(R.string.updated_days_ago, days)
		}
	}
	return BuyerOverviewUI(
		name = extractName(),
		isBuyerVerified = buyer.isVerified,
		price = setPrice(),
		subHeading = listOf(buyer.taluk, cropVariety),
		lastUpdated = setLastUpdated(context),
		buyerId = buyer.buyerId,
		priceId = id,
		cropType = cropType
	)
}