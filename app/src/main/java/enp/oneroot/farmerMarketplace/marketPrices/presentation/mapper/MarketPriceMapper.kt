package enp.oneroot.farmerMarketplace.marketPrices.presentation.mapper

import android.content.Context
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.utils.DateCalculator
import enp.oneroot.farmerMarketplace.marketPrices.domain.modals.Market
import enp.oneroot.farmerMarketplace.marketPrices.domain.modals.MarketPrice
import enp.oneroot.farmerMarketplace.marketPrices.presentation.modals.MarketPriceUi
import enp.oneroot.farmerMarketplace.marketPrices.presentation.modals.MarketUi

fun Market.toMarketUi(context: Context): MarketUi {
	
	fun setLastUpdated(context: Context): String {
		return if(marketPrices.isEmpty()) {
			""
		}else {
			val days = DateCalculator.daysBefore(marketPrices.sortedByDescending { it.updatedAt }[0].updatedAt)
			context.getString(R.string.updated_days_ago, days)
		}
	}
	
	return MarketUi(
		marketId = id,
		name = name,
		lastUpdated = setLastUpdated(context),
		marketPrices = marketPrices.map { it.toMarketPriceUi() },
	)
}

fun MarketPrice.toMarketPriceUi(): MarketPriceUi {
	fun setPrice(): String {
		val unitMap = mapOf(
			CropTypes.TENDER_COCONUT to "nut",
			CropTypes.DRY_COCONUT to "kg",
			CropTypes.TURMERIC to "kg",
			CropTypes.BANANA to "kg"
		)
		return "₹ $price/${unitMap[cropType]}"
	}
	
	return MarketPriceUi(
		cropVariety = cropVariety,
		price = setPrice(),
		marketPriceId = id,
		cropType = cropType,
	)
}

