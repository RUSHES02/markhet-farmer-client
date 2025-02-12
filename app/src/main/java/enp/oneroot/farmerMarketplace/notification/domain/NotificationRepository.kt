package enp.oneroot.farmerMarketplace.notification.domain

import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer
import enp.oneroot.farmerMarketplace.home.domain.modal.Price

interface NotificationRepository {
	suspend fun getBuyer(buyerId: String): Result<Buyer, NetworkError>
	suspend fun getPriceById(priceId: String): Result<Price, NetworkError>
}