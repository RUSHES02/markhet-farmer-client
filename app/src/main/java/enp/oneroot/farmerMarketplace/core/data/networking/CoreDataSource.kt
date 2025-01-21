package enp.oneroot.farmerMarketplace.core.data.networking

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.FarmerDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.RefreshTokenRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.UpdateFcmTokenRequest
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class CoreDataSource(
	private val httpClient: HttpClient
) {
	suspend fun refreshAccessToken(
		request: RefreshTokenRequest
	): Result<RefreshTokenDto, NetworkError> {
		return safeCall<RefreshTokenDto> {
			httpClient.post(
				urlString = constructUrl("/auth/refresh")
			) {
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}
	}
	
	suspend fun updateFcmToken(
		request: UpdateFcmTokenRequest,
		userId: String
	): Result<FarmerDto, NetworkError> {
		return safeCall<FarmerDto> {
			httpClient.patch(
				urlString = constructUrl("/user/${userId}/fcm-token")
			) {
				contentType(ContentType.Application.Json)
				setBody(request)
			}
		}
	}
}