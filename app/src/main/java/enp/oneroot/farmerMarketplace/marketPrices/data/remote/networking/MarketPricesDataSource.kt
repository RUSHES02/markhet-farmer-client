package enp.oneroot.farmerMarketplace.marketPrices.data.remote.networking

import enp.oneroot.farmerMarketplace.core.data.networking.constructUrl
import enp.oneroot.farmerMarketplace.core.data.networking.safeCall
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.map
import enp.oneroot.farmerMarketplace.marketPrices.data.remote.dto.MarketResponse
import enp.oneroot.farmerMarketplace.marketPrices.data.remote.mapper.toMarket
import enp.oneroot.farmerMarketplace.marketPrices.domain.modals.Market
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class MarketPricesDataSource(
	private val httpClient: HttpClient
) {
	
	suspend fun fetchMarketPrices(crop: String): Result<List<Market>, NetworkError> {
		return safeCall<MarketResponse> {
			httpClient.get(
				urlString = constructUrl("/markets/farmers")
			){
				parameter("page", 1)
				parameter("limit", 100)
				parameter("cropNames__contains[]", crop)
				parameter("origin", "FARMER")
			}
		}.map { it.data.map { it.toMarket() } }
	}
}