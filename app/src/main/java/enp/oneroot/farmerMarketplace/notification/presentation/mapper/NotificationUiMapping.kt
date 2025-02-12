package enp.oneroot.farmerMarketplace.notification.presentation.mapper

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.modal.BuyerOverviewUI
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer

fun Buyer.toBuyerOverUi(): BuyerOverviewUI {
	fun extractName(): String {
		return name?.split(" ")[0] ?: "--"
	}
	
	fun setPrice(): String {
		val unitMap = mapOf(
			CropTypes.TENDER_COCONUT to "nut",
			CropTypes.DRY_COCONUT to "kg",
			CropTypes.TURMERIC to "kg",
			CropTypes.BANANA to "kg"
		)
		return "₹ --/${unitMap[cropType]}"
	}

	return BuyerOverviewUI(
		name = extractName(),
		isBuyerVerified = isVerified,
		price = setPrice(),
		subHeading = listOf(taluk),
		buyerId = buyerId,
		priceId = "",
		cropType = cropType ?: CropTypes.TENDER_COCONUT,
		lastUpdated = "",
	)
}