package enp.oneroot.farmerMarketplace.spalsh.data.repository

import enp.oneroot.farmerMarketplace.core.data.local.LastSessionManager
import enp.oneroot.farmerMarketplace.core.data.local.TokenManager
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmDao
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmerDao
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.spalsh.data.networking.SplashDataSource
import enp.oneroot.farmerMarketplace.spalsh.domain.SplashRepository

class SplashRepositoryImpl(
	private val splashDataSource: SplashDataSource,
	private val tokenManager: TokenManager,
	private val lastSessionManager: LastSessionManager,
	private val farmerDao: FarmerDao,
	private val farmDao: FarmDao
): SplashRepository {
	override suspend fun verifyToken(): Result<Unit, NetworkError> {
		val response = splashDataSource.verifyToken()
		return response
	}
	
	override suspend fun clearStorage() {
		tokenManager.clearToken()
		lastSessionManager.clearLastSession()
		farmerDao.deleteFarmer()
		farmDao.deleteFarms()
	}
}