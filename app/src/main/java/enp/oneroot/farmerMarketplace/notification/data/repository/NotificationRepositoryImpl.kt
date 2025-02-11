package enp.oneroot.farmerMarketplace.notification.data.repository

import android.util.Log
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer
import enp.oneroot.farmerMarketplace.notification.data.remote.networking.NotificationDataSource
import enp.oneroot.farmerMarketplace.notification.domain.NotificationRepository

class NotificationRepositoryImpl(
	private val notificationDataSource: NotificationDataSource
): NotificationRepository {
	override suspend fun getBuyer(buyerId: String): Result<Buyer, NetworkError> {
		val response = notificationDataSource.getBuyer(buyerId)
		Log.d("NotiRepo", "DeepLink: $response")
		return response
	}
}