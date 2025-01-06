package com.example.markhetfarmerclient.crops.data.remote.networking

import com.example.markhetfarmerclient.core.data.networking.constructUrl
import com.example.markhetfarmerclient.core.data.networking.safeCall
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.domain.util.map
import com.example.markhetfarmerclient.crops.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.crops.data.remote.mapper.toBanana
import com.example.markhetfarmerclient.crops.data.remote.mapper.toDryCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTenderCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTurmeric
import com.example.markhetfarmerclient.crops.data.remote.request.BananaRequest
import com.example.markhetfarmerclient.crops.data.remote.request.DryCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TenderCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TurmericRequest
import com.example.markhetfarmerclient.crops.data.util.toNonNullMap
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class CropsDataSource(
	private val httpClient: HttpClient
){
	
	suspend fun createTenderCoconut(request: TenderCoconutRequest, farmId: String): Result<TenderCoconut, NetworkError> {
		return safeCall<TenderCoconutDto> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/tender-coconut")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}.map { it.toTenderCoconut() }
	}
	
	suspend fun updateTenderCoconut(request: TenderCoconutRequest, cropId: String): Result<TenderCoconut, NetworkError> {
		return safeCall<TenderCoconutDto> {
			httpClient.post(
				urlString = constructUrl("/crops/tender-coconut/${cropId}")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}.map { it.toTenderCoconut() }
	}
	
	suspend fun createDryCoconut(request: DryCoconutRequest, farmId: String): Result<DryCoconut, NetworkError> {
		return safeCall<DryCoconutDto> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/dry-coconut")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}.map { it.toDryCoconut() }
	}
	
	suspend fun updateDryCoconut(request: DryCoconutRequest, cropId: String): Result<DryCoconut, NetworkError> {
		return safeCall<DryCoconutDto> {
			httpClient.post(
				urlString = constructUrl("/crops/dry-coconut/${cropId}")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}.map { it.toDryCoconut() }
	}
	
	suspend fun createTurmeric(request: TurmericRequest, farmId: String): Result<Turmeric, NetworkError> {
		return safeCall<TurmericDto> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/turmeric")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}.map { it.toTurmeric() }
	}
	
	suspend fun updateTurmeric(request: TurmericRequest, cropId: String): Result<Turmeric, NetworkError> {
		return safeCall<TurmericDto> {
			httpClient.post(
				urlString = constructUrl("/crops/turmeric/${cropId}")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}.map { it.toTurmeric() }
	}
	
	suspend fun createBanana(request: BananaRequest, farmId: String): Result<Banana, NetworkError> {
		return safeCall<BananaDto> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/banana")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}.map { it.toBanana() }
	}
	
	suspend fun updateBanana(request: BananaRequest, cropId: String): Result<Banana, NetworkError> {
		return safeCall<BananaDto> {
			httpClient.post(
				urlString = constructUrl("/crops/banana/${cropId}")
			) {
				setBody(
					toNonNullMap(request)
				)
			}
		}.map { it.toBanana() }
	}
}