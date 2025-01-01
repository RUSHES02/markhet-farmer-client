package com.example.markhetfarmerclient.priceControl.domain

import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.priceControl.domain.modal.Price
import com.example.markhetfarmerclient.priceControl.domain.modal.PriceList
import com.example.markhetfarmerclient.priceControl.domain.modal.PriceUpdate

interface PriceRepository {
	suspend fun createDailyPrice(cropName: String, cropVariety: String, price: Double): Result<PriceUpdate, NetworkError>
	suspend fun getDailyPrice(): Result<PriceList, NetworkError>
	suspend fun updatePrice(id: String, price: Double): Result<PriceUpdate, NetworkError>
	suspend fun upsertPriceLocal(price: Price)
	suspend fun getDailyPriceFromLocal(): Result<PriceList, NetworkError>
	suspend fun getPriceByVariety(variety: String): Price?
}