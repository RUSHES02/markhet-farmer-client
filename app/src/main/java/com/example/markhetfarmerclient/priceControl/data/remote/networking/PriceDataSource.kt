package com.example.markhetfarmerclient.priceControl.data.remote.networking

import com.example.markhetfarmerclient.core.data.networking.constructUrl
import com.example.markhetfarmerclient.core.data.networking.safeCall
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.domain.util.map
import com.example.markhetfarmerclient.priceControl.data.remote.dto.CreateDailyPriceDto
import com.example.markhetfarmerclient.priceControl.data.remote.dto.GetDailyPriceDto
import com.example.markhetfarmerclient.priceControl.data.remote.dto.UpdatePriceDto
import com.example.markhetfarmerclient.priceControl.data.remote.mapper.toPriceList
import com.example.markhetfarmerclient.priceControl.data.remote.mapper.toPriceUpdate
import com.example.markhetfarmerclient.priceControl.data.remote.request.CreateDailyPriceRequest
import com.example.markhetfarmerclient.priceControl.data.remote.request.UpdatePriceRequest
import com.example.markhetfarmerclient.priceControl.domain.modal.PriceList
import com.example.markhetfarmerclient.priceControl.domain.modal.PriceUpdate
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class PriceDataSource(
	private val httpClient: HttpClient
) {
	val TAG = "PriceCtrlDataSource"
	
	suspend fun createDailyPrice(request: CreateDailyPriceRequest): Result<PriceUpdate, NetworkError>{
		return safeCall<CreateDailyPriceDto> {
			httpClient.post(
				urlString = constructUrl("/daily-prices")
			){
				setBody(request)
			}
		}.map { it.toPriceUpdate() }
	}
	
	suspend fun getDailyPrice(): Result<PriceList, NetworkError>{
		return safeCall<GetDailyPriceDto> {
			httpClient.get(
				urlString = constructUrl("/daily-prices")
			){
				headers{
					append("Accept-Language", "en")
				}
			}
		}.map { it.toPriceList() }
	}
	
	suspend fun updatePrice(id: String,request: UpdatePriceRequest): Result<PriceUpdate, NetworkError>{
		return safeCall<UpdatePriceDto> {
			httpClient.patch(
				urlString = constructUrl("/daily-prices/${id}"),
			){
				url {
						parameters.append("id", id)
				}
				setBody(request)
			}
		}.map { it.toPriceUpdate() }
	}
}