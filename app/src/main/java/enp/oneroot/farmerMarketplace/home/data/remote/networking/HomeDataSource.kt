package enp.oneroot.farmerMarketplace.home.data.remote.networking

import enp.oneroot.farmerMarketplace.core.data.networking.constructUrl
import enp.oneroot.farmerMarketplace.core.data.networking.cropJson
import enp.oneroot.farmerMarketplace.core.data.networking.parseJsonElement
import enp.oneroot.farmerMarketplace.core.data.networking.safeCall
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.map
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.GetCropDto
import enp.oneroot.farmerMarketplace.home.data.remote.dto.GetBuyerResponse
import enp.oneroot.farmerMarketplace.home.data.remote.mapper.toBuyer
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class HomeDataSource(
	private val httpClient: HttpClient
) {
	
	suspend fun getCropById(
		crop: String,
		id: String,
	): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/crops/$id")
			){
				parameter("cropName", crop)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
	
	suspend fun getBuyers(
		crop: String,
		page: Int,
		limit: Int
	): Result<List<Buyer>, NetworkError> {
//		val encodedCropName = crop.replace(" ", "%20")
		return safeCall<GetBuyerResponse> {
			httpClient.get(
				urlString = constructUrl("/users")
			){
				parameter("identity", "BUYER")
				parameter("page", page)
				parameter("limit", limit)
				parameter("cropNames__contains[]", crop)
			}
		}.map { response ->
			response.data.map { buyerDto ->
				// Handle cases where meta is null or empty
				val parsedMeta = buyerDto.meta
					?.filterNotNull()
					?.filter { it.key.isNotBlank() } // Ensure keys are valid
					?.associate { it.key to parseJsonElement(it.value) }
					?: emptyMap()
				
				buyerDto.toBuyer(parsedMeta)
			}
		}
	}
}