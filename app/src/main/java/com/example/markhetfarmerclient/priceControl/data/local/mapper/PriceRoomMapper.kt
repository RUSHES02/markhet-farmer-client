package com.example.markhetfarmerclient.priceControl.data.local.mapper

import com.example.markhetfarmerclient.priceControl.data.local.entity.PriceEntity
import com.example.markhetfarmerclient.priceControl.domain.modal.Price

fun Price.toPriceEntity(): PriceEntity{
	return PriceEntity(
		id = id,
		cropName = cropName,
		cropVariety = cropVariety,
		price = price
	)
}

fun PriceEntity.toPrice(): Price {
	return Price(
		cropName = cropName,
		cropVariety = cropVariety,
		id = id,
		price = price
	)
}