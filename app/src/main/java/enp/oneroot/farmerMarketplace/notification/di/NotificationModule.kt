package enp.oneroot.farmerMarketplace.notification.di

import enp.oneroot.farmerMarketplace.notification.data.remote.networking.NotificationDataSource
import enp.oneroot.farmerMarketplace.notification.data.repository.NotificationRepositoryImpl
import enp.oneroot.farmerMarketplace.notification.domain.NotificationRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val notificationModule = module{
	single { NotificationDataSource(get()) }
	singleOf(::NotificationRepositoryImpl).bind<NotificationRepository>()
}