package com.example.markhetfarmerclient.priceControl.data.repository

import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.presentation.utils.NetworkMonitor
import com.example.markhetfarmerclient.priceControl.data.local.dao.PriceDao
import com.example.markhetfarmerclient.priceControl.data.local.mapper.toPrice
import com.example.markhetfarmerclient.priceControl.data.local.mapper.toPriceEntity
import com.example.markhetfarmerclient.priceControl.data.remote.networking.PriceDataSource
import com.example.markhetfarmerclient.priceControl.data.remote.request.CreateDailyPriceRequest
import com.example.markhetfarmerclient.priceControl.data.remote.request.UpdatePriceRequest
import com.example.markhetfarmerclient.priceControl.domain.PriceRepository
import com.example.markhetfarmerclient.priceControl.domain.modal.Price
import com.example.markhetfarmerclient.priceControl.domain.modal.PriceList
import com.example.markhetfarmerclient.priceControl.domain.modal.PriceUpdate
import kotlinx.coroutines.flow.first

class PriceRepositoryImpl(
	private val priceDataSource: PriceDataSource,
	private val priceDao: PriceDao,
	private val networkMonitor: NetworkMonitor
): PriceRepository {
	
	override suspend fun createDailyPrice(
		cropName: String,
		cropVariety: String,
		price: Double,
	): Result<PriceUpdate, NetworkError> {
		val response = priceDataSource.createDailyPrice(
			CreateDailyPriceRequest(
				cropName = cropName,
				cropVariety = cropVariety,
				price = price
			)
		)
		
		when(response){
			is Result.Error -> {
			}
			is Result.Success -> {
				upsertPriceLocal(response.data.price)
			}
		}
		
		return response
	}
	
	override suspend fun getDailyPrice(): Result<PriceList, NetworkError> {
		val isConnected = networkMonitor.isConnected.first()
		return if (isConnected) {
			val response = priceDataSource.getDailyPrice()
			when (response) {
				is Result.Success -> {
					response.data.priceList.forEach { price ->
						upsertPriceLocal(price)
					}
					Result.Success(response.data)
				}
				is Result.Error -> {
					getDailyPriceFromLocal()
				}
			}
		} else {
			getDailyPriceFromLocal()
		}
	}
	
	
	override suspend fun getDailyPriceFromLocal(): Result<PriceList, NetworkError> {
		val priceList = priceDao.getAllPrice()?.map { it.toPrice() } ?: emptyList()
		
		return if (priceList.isNotEmpty()) {
			Result.Success(
				PriceList(
					message = "Fetched From Local",
					status = 205,
					priceList = priceList
				)
			)
		} else {
			Result.Error(NetworkError.UnknownError)
		}
	}
	
	override suspend fun getPriceByVariety(variety: String): Price? {
		return priceDao.getPriceByVariety(variety)?.toPrice()
	}
	
	override suspend fun updatePrice(
		id: String,
		price: Double,
	): Result<PriceUpdate, NetworkError> {
		val response = priceDataSource.updatePrice(
			id = id,
			request = UpdatePriceRequest(
				price = price
			)
		)
		
		when(response){
			is Result.Error -> {
			}
			is Result.Success -> {
				upsertPriceLocal(response.data.price)
			}
		}
		return response
	}
	
	override suspend fun upsertPriceLocal(price: Price) {
		priceDao.upsertPrice(price.toPriceEntity())
	}
}