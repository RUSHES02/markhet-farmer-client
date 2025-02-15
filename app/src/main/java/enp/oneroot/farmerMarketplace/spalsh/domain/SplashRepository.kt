package enp.oneroot.farmerMarketplace.spalsh.domain

import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result

interface SplashRepository {
	suspend fun verifyToken(): Result<Unit, NetworkError>
	suspend fun clearStorage()
}