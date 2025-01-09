package com.example.markhetfarmerclient.home.data.remote.networking

import com.example.markhetfarmerclient.core.data.networking.constructUrl
import com.example.markhetfarmerclient.core.data.networking.cropJson
import com.example.markhetfarmerclient.core.data.networking.safeCall
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.domain.util.map
import com.example.markhetfarmerclient.crops.data.remote.dto.GetCropDto
import com.example.markhetfarmerclient.home.data.remote.dto.GetPricesDto
import com.example.markhetfarmerclient.home.data.remote.mapper.toPrice
import com.example.markhetfarmerclient.home.domain.modal.Price
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.parameter
import java.net.URLEncoder

class HomeDataSource(
	private val httpClient: HttpClient
) {
	
	private val TAG = "HomeDataSource"
	
	suspend fun getCropById(
		crop: String,
		id: String,
	): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/crops/$id")
			){
				parameter("cropName", crop)
				headers{
					append("Accept-Language", "en")
				}
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun getBuyers(
		crop: String,
		page: Int,
		limit: Int
	): Result<List<Price>, NetworkError> {
		val encodedCropName = crop.replace(" ", "%20")
		return safeCall<GetPricesDto> {
			httpClient.get(
				urlString = constructUrl("/daily-prices/crop/${encodedCropName}")
			){
				parameter("page", page)
				parameter("limit", limit)
				headers{
					append("Accept-Language", "en")
				}
			}
		}.map { it.data.map { it.toPrice() } }
	}
}