package enp.oneroot.farmerMarketplace.bookings.di

import enp.oneroot.farmerMarketplace.bookings.data.remote.networking.BookingsDataSource
import enp.oneroot.farmerMarketplace.bookings.data.repository.BookingsRepositoryImpl
import enp.oneroot.farmerMarketplace.bookings.domain.BookingsRepository
import enp.oneroot.farmerMarketplace.bookings.presentation.viewModel.BookingsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val bookingsModule = module {
	single { BookingsDataSource(get()) }
	singleOf(::BookingsRepositoryImpl).bind<BookingsRepository>()
	viewModelOf(::BookingsViewModel)
}