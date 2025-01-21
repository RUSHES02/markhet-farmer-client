package enp.oneroot.farmerMarketplace.crops.data.remote.networking

import enp.oneroot.farmerMarketplace.core.data.networking.constructUrl
import enp.oneroot.farmerMarketplace.core.data.networking.cropJson
import enp.oneroot.farmerMarketplace.core.data.networking.safeCall
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.map
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.GetCropDto
import enp.oneroot.farmerMarketplace.crops.data.remote.request.BananaRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.DryCoconutRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.TenderCoconutRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.TurmericRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.toJsonObject
import io.ktor.client.HttpClient
import io.ktor.client.request.delete
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class CropsDataSource(
	private val httpClient: HttpClient
){
	
	suspend fun createTenderCoconut(request: TenderCoconutRequest, farmId: String): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/tender-coconut")
			) {
				setBody(
					request.toJsonObject()
				)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun updateTenderCoconut(request: TenderCoconutRequest, cropId: String): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.patch(
				urlString = constructUrl("/crops/tender-coconut/${cropId}")
			) {
				setBody(
					request.toJsonObject()
				)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun createDryCoconut(request: DryCoconutRequest, farmId: String): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/dry-coconut")
			) {
				setBody(
					request.toJsonObject()
				)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun updateDryCoconut(request: DryCoconutRequest, cropId: String): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.patch(
				urlString = constructUrl("/crops/dry-coconut/${cropId}")
			) {
				setBody(
					request.toJsonObject()
				)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun createTurmeric(request: TurmericRequest, farmId: String): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/turmeric")
			) {
				setBody(
					request.toJsonObject()
				)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun updateTurmeric(request: TurmericRequest, cropId: String): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.patch(
				urlString = constructUrl("/crops/turmeric/${cropId}")
			) {
				setBody(
					request.toJsonObject()
				)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun createBanana(request: BananaRequest, farmId: String): Result<GetCropDto, NetworkError> {
		return safeCall<String>{
			httpClient.post(
				urlString = constructUrl("/crops/${farmId}/banana")
			) {
				setBody(
					request.toJsonObject()
				)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun updateBanana(request: BananaRequest, cropId: String): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.patch(
				urlString = constructUrl("/crops/banana/${cropId}")
			) {
				setBody(
					request.toJsonObject()
				)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun deleteCrop(cropId: String, cropName: String): Result<Unit, NetworkError> {
		return safeCall {
			httpClient.delete(
				urlString = constructUrl("/crops/${cropId}")
			) {
				parameter("cropName", cropName)
			}
		}
	}
}