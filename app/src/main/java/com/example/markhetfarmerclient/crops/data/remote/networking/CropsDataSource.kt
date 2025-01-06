package com.example.markhetfarmerclient.crops.data.remote.networking

import com.example.markhetfarmerclient.crops.data.remote.dto.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.dto.TurmericDto
import com.example.markhetfarmerclient.core.data.networking.constructUrl
import com.example.markhetfarmerclient.core.data.networking.safeCall
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.crops.data.remote.request.BananaRequest
import com.example.markhetfarmerclient.crops.data.remote.request.DryCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TenderCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TurmericRequest
import com.example.markhetfarmerclient.crops.data.util.toNonNullMap
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class CropsDataSource(
	private val httpClient: HttpClient
){
	
	suspend fun createTenderCoconut(request: TenderCoconutRequest, farmId: String): Result<TenderCoconutDto, NetworkError> {
		return safeCall<TenderCoconutDto> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/tender-coconut")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}
	}
	
	suspend fun updateTenderCoconut(request: TenderCoconutRequest, cropId: String): Result<TenderCoconutDto, NetworkError> {
		return safeCall<TenderCoconutDto> {
			httpClient.post(
				urlString = constructUrl("/crops/tender-coconut/${cropId}")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}
	}
	
	suspend fun createDryCoconut(request: DryCoconutRequest, farmId: String): Result<DryCoconutDto, NetworkError> {
		return safeCall<DryCoconutDto> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/dry-coconut")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}
	}
	
	suspend fun updateDryCoconut(request: DryCoconutRequest, cropId: String): Result<DryCoconutDto, NetworkError> {
		return safeCall<DryCoconutDto> {
			httpClient.post(
				urlString = constructUrl("/crops/dry-coconut/${cropId}")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}
	}
	
	suspend fun createTurmeric(request: TurmericRequest, farmId: String): Result<TurmericDto, NetworkError> {
		return safeCall<TurmericDto> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/turmeric")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}
	}
	
	suspend fun updateTurmeric(request: TurmericRequest, cropId: String): Result<TurmericDto, NetworkError> {
		return safeCall<TurmericDto> {
			httpClient.post(
				urlString = constructUrl("/crops/turmeric/${cropId}")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}
	}
	
	suspend fun createBanana(request: BananaRequest, farmId: String): Result<BananaDto, NetworkError> {
		return safeCall<BananaDto> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/banana")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}
	}
	
	suspend fun updateBanana(request: BananaRequest, cropId: String): Result<BananaDto, NetworkError> {
		return safeCall<BananaDto> {
			httpClient.post(
				urlString = constructUrl("/crops/banana/${cropId}")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}
	}
}