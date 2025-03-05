package enp.oneroot.farmerMarketplace

import android.app.Application
import enp.oneroot.farmerMarketplace.authentication.di.authModule
import enp.oneroot.farmerMarketplace.bookings.di.bookingsModule
import enp.oneroot.farmerMarketplace.calls.di.callsModule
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

class MarkhetFarmerApp: Application() {
	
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
}