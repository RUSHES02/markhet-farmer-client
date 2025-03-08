package enp.oneroot.farmerMarketplace.notification.data.remote.networking

import enp.oneroot.farmerMarketplace.core.data.networking.constructUrl
import enp.oneroot.farmerMarketplace.core.data.networking.safeCall
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.map
import enp.oneroot.farmerMarketplace.home.data.remote.mapper.toBuyer
import enp.oneroot.farmerMarketplace.home.data.remote.mapper.toPrice
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer
import enp.oneroot.farmerMarketplace.home.domain.modal.Price
import enp.oneroot.farmerMarketplace.notification.data.remote.dto.BuyerResponse
import enp.oneroot.farmerMarketplace.notification.data.remote.dto.PriceResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class NotificationDataSource(
	private val httpClient: HttpClient
) {
	
	suspend fun getBuyer(buyerId: String): Result<Buyer, NetworkError> {
		return safeCall<BuyerResponse> {
			httpClient.get(
				urlString = constructUrl("/users/${buyerId}")
			)
		}.map { it.data.toBuyer() }
	}
	
	suspend fun getPriceById(priceId: String): Result<Price, NetworkError> {
		return safeCall<PriceResponse> {
			httpClient.get(
				urlString = constructUrl("/daily-prices/${priceId}")
			)
		}.map { it.data.toPrice() }
	}
}