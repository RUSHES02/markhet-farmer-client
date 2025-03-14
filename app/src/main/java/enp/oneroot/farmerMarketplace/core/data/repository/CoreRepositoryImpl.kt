package enp.oneroot.farmerMarketplace.core.data.repository

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.FarmerDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.RefreshTokenRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.UpdateFcmTokenRequest
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmerDao
import enp.oneroot.farmerMarketplace.core.data.local.mapper.toFarmer
import enp.oneroot.farmerMarketplace.core.data.networking.CoreDataSource
import enp.oneroot.farmerMarketplace.core.domain.CoreRepository
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class CoreRepositoryImpl(
	private val farmerDao: FarmerDao,
	private val coreDataSource: CoreDataSource
): CoreRepository {
	override suspend fun refreshToken(
		refreshToken: String,
		accessToken: String,
	): Result<RefreshTokenDto, NetworkError> {
		val response = coreDataSource.refreshAccessToken(
			RefreshTokenRequest(
				refreshToken = refreshToken,
			)
		)
		return response
	}
	
	override suspend fun updateFcmToken(
		deviceId: String?,
		fcmToken: String,
		userId: String,
	): Result<FarmerDto, NetworkError> {
		val farmer = farmerDao.getFarmerDetails().map { entity ->
			entity.toFarmer()
		}.first()
		
		val response = coreDataSource.updateFcmToken(
			request = UpdateFcmTokenRequest(
				fcmToken = fcmToken
			),
			userId = farmer?.farmerId ?: ""
		)
		return response
	}
}