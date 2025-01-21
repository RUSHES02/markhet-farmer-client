package enp.oneroot.farmerMarketplace.spalsh.data.repository

import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.spalsh.data.networking.SplashDataSource
import enp.oneroot.farmerMarketplace.spalsh.domain.SplashRepository

class SplashRepositoryImpl(
	private val splashDataSource: SplashDataSource
): SplashRepository {
	override suspend fun verifyToken(): Result<Unit, NetworkError> {
		val response = splashDataSource.verifyToken()
		return response
	}
}