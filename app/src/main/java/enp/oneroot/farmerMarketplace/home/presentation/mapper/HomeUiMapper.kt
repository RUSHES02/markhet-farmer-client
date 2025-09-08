package enp.oneroot.farmerMarketplace.home.presentation.mapper

import android.content.Context
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.utils.DateCalculator
import enp.oneroot.farmerMarketplace.home.domain.modal.Price
import enp.oneroot.farmerMarketplace.core.presentation.modal.BuyerOverviewUI
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer
import enp.oneroot.farmerMarketplace.home.presentation.modals.PriceUi
import kotlin.collections.get

fun Buyer.toBuyerOverUi(context: Context): BuyerOverviewUI {
	fun extractName(): String {
		return name?.split(" ")[0] ?: "--"
	}
	
	fun setLastUpdated(context: Context): String {
		return if(dailyPrices.isEmpty()) {
			""
		}else {
			val days = DateCalculator.daysBefore(dailyPrices.sortedByDescending { it.updatedAt }[0].updatedAt)
			context.getString(R.string.updated_days_ago, days)
		}
	}
	
	return BuyerOverviewUI(
		name = extractName(),
		isBuyerVerified = isVerified,
		isActive = isActive,
		subHeading = listOf(taluk),
		buyerId = buyerId,
		cropType = cropType,
		lastUpdated = setLastUpdated(context),
		dailyPrices = dailyPrices
			.sortedByDescending { it.price }
			.map { it.toPriceUi() }
	)
}

fun Price.toPriceUi(): PriceUi {
	
	fun setPrice(): String {
		val unitMap = mapOf(
			CropTypes.TENDER_COCONUT to "nut",
			CropTypes.DRY_COCONUT to "kg",
			CropTypes.TURMERIC to "kg",
			CropTypes.BANANA to "kg",
			CropTypes.MAIZE to "quintal",
			CropTypes.SUNFLOWER to "quintal"
		)
		return "₹ $price/${unitMap[cropType]}"
	}
	
	return PriceUi(
		price = setPrice(),
		priceId = id,
		variety = cropVariety!!,
	)
}