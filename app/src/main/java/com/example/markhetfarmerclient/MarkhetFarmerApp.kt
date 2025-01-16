package com.example.markhetfarmerclient

import android.app.Application
import com.example.markhetfarmerclient.authentication.di.authModule
import com.example.markhetfarmerclient.bookings.di.bookingsModule
import com.example.markhetfarmerclient.calls.di.callsModule
import com.example.markhetfarmerclient.core.di.appModule
import com.example.markhetfarmerclient.crops.di.cropModule
import com.example.markhetfarmerclient.home.di.homeModule
import com.example.markhetfarmerclient.profile.di.profileModule
import com.example.markhetfarmerclient.spalsh.di.splashModule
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
				callsModule
			)
		}
	}
}