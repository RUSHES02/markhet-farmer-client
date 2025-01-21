package enp.oneroot.farmerMarketplace.spalsh.data.networking

import enp.oneroot.farmerMarketplace.core.data.networking.constructUrl
import enp.oneroot.farmerMarketplace.core.data.networking.safeCall
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.post

class SplashDataSource(
	private val httpClient: HttpClient,
) {
	private val TAG = "Splash Data Source"
	
	suspend fun verifyToken(): Result<Unit, NetworkError> {
		return safeCall {
			httpClient.post(
				urlString = constructUrl("/auth/verify-token")
			)
		}
	}
}