package enp.oneroot.farmerMarketplace.marketPrices.data.remote.mapper

import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper
import enp.oneroot.farmerMarketplace.marketPrices.data.remote.dto.MarketDto
import enp.oneroot.farmerMarketplace.marketPrices.data.remote.dto.MarketPriceDto
import enp.oneroot.farmerMarketplace.marketPrices.domain.modals.Market
import enp.oneroot.farmerMarketplace.marketPrices.domain.modals.MarketPrice

fun MarketDto.toMarket(): Market {
	return Market(
		createdAt = createdAt,
		cropNames = cropNames ?: emptyList(),
		district = district ?: "",
		id = id ?: "",
		marketPrices = marketPrices?.map { it.toMarketPrice() } ?: emptyList<MarketPrice>(),
		name = name ?: "",
		pincode = pincode ?: "",
		taluk = taluk ?: "",
		updatedAt = updatedAt
	)
}

fun MarketPriceDto.toMarketPrice(): MarketPrice {
	return MarketPrice(
		createdAt = createdAt,
		cropType = CropHelper.getCropType(cropName?: ""),
		cropVariety = cropVariety ?: "",
		id = id ?: "",
		price = price ?: 0.0f,
		updatedAt = updatedAt
	)
}