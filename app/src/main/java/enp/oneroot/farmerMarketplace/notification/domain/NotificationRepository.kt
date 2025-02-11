package enp.oneroot.farmerMarketplace.notification.domain

import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer

interface NotificationRepository {
	suspend fun getBuyer(buyerId: String): Result<Buyer, NetworkError>
}