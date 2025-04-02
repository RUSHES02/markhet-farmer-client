package enp.oneroot.farmerMarketplace

import android.Manifest
import android.app.Application
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.net.toUri
import com.clevertap.android.sdk.pushnotification.amp.CTPushAmpListener
import enp.oneroot.farmerMarketplace.authentication.di.authModule
import enp.oneroot.farmerMarketplace.bookings.di.bookingsModule
import enp.oneroot.farmerMarketplace.calls.di.callsModule
import enp.oneroot.farmerMarketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.farmerMarketplace.core.di.appModule
import enp.oneroot.farmerMarketplace.crops.di.cropModule
import enp.oneroot.farmerMarketplace.home.di.homeModule
import enp.oneroot.farmerMarketplace.marketPrices.di.marketPriceModule
import enp.oneroot.farmerMarketplace.notification.di.notificationModule
import enp.oneroot.farmerMarketplace.profile.di.profileModule
import enp.oneroot.farmerMarketplace.spalsh.di.splashModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext
import org.koin.core.logger.Level
import java.util.Locale
import java.util.UUID

class MarkhetFarmerApp: Application(), CTPushAmpListener {
	
	override fun onCreate() {
		super.onCreate()
		GlobalContext.startKoin {
			androidContext(this@MarkhetFarmerApp)
			androidLogger(Level.DEBUG)
			modules(
				appModule,
				authModule,
				profileModule,
				homeModule,
				splashModule,
				cropModule,
				bookingsModule,
				callsModule,
				notificationModule,
				marketPriceModule
			)
		}
	}

	override fun onPushAmpPayloadReceived(p0: Bundle?) {
		Log.d("CTPushAmp", "Received Pull Notification Payload: $p0")

		// Extract data from CleverTap Pull Notification
		val title = p0?.getString("nt") ?: "Markhet Farmer"
		val message = p0?.getString("nm") ?: "Missed to check the app"
		val deepLink = p0?.getString("wzrk_dl") ?: p0?.getString("link")
		val page = p0?.getString("page")
		val notificationRoute = "https://oneroot.farm/farmer/" +
				when(page?.toUpperCase(Locale.ROOT)){
					"HOME" -> NotificationRoutes.HOME
					"PRICE" -> NotificationRoutes.PRICE
					"PROFILE" -> NotificationRoutes.PROFILE
					"CALLS" -> NotificationRoutes.CALLS
					"BOOKINGS" -> NotificationRoutes.BOOKINGS
					else -> NotificationRoutes.HOME
				}
		// Call showNotification() with extracted data
		showNotification(
			title = title,
			message = message,
			deepLink = deepLink ?: notificationRoute,
		)
	}

	fun showNotification(
		title: String,
		message: String,
		deepLink: String? = null,
	) {
		Log.d("FCM", "Received DeepLink: $deepLink")
		val channelId = "default_channel_id"
		val intent = Intent(Intent.ACTION_VIEW).apply {
			data = deepLink?.toUri()
			setPackage(packageName)
			flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
		}
		val requestCode = (System.currentTimeMillis() % Int.MAX_VALUE).toInt()

		val pendingIntent = PendingIntent.getActivity(
			this,
			requestCode,
			intent,
			PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
		)

		val notificationBuilder = NotificationCompat.Builder(this, channelId)
			.setSmallIcon(R.drawable.img_markhet_farmer)
			.setContentTitle(title)
			.setContentText(message)
			.setContentIntent(pendingIntent)
			.setAutoCancel(true)
			.setPriority(NotificationCompat.PRIORITY_MAX)

		val notificationManager = NotificationManagerCompat.from(this)
		if (ActivityCompat.checkSelfPermission(
				this,
				Manifest.permission.POST_NOTIFICATIONS
			) != PackageManager.PERMISSION_GRANTED
		) {
			return
		}
		val notificationId = UUID.randomUUID().hashCode()
		notificationManager.notify(notificationId, notificationBuilder.build())
	}
}