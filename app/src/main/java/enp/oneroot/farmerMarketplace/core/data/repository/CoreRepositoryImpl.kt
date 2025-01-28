package enp.oneroot.farmerMarketplace.core.data.repository

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.FarmerDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.RefreshTokenRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.UpdateFcmTokenRequest
import enp.oneroot.farmerMarketplace.core.data.networking.CoreDataSource
import enp.oneroot.farmerMarketplace.core.domain.CoreRepository
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result

class CoreRepositoryImpl(
	private val coreDataSource: CoreDataSource
): CoreRepository {
	override suspend fun refreshToken(
		refreshToken: String,
		accessToken: String,
	): Result<RefreshTokenDto, NetworkError> {
		val response = coreDataSource.refreshAccessToken(
			RefreshTokenRequest(
				refreshToken = refreshToken,
//				accessToken = accessToken
			)
		)
		
		return response
	}
	
	override suspend fun updateFcmToken(
		deviceId: String?,
		fcmToken: String,
		userId: String,
	): Result<FarmerDto, NetworkError> {
		val response = coreDataSource.updateFcmToken(
			request = UpdateFcmTokenRequest(
				fcmToken = fcmToken
			),
			userId = userId
		)
		
		return response
	}
}