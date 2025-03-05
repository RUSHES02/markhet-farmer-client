package enp.oneroot.farmerMarketplace.marketPrices.di

import enp.oneroot.farmerMarketplace.marketPrices.data.remote.networking.MarketPricesDataSource
import enp.oneroot.farmerMarketplace.marketPrices.data.repository.MarketPriceRepositoryImpl
import enp.oneroot.farmerMarketplace.marketPrices.domain.MarketPriceRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val marketPriceModule = module {
	single { MarketPricesDataSource(get()) }
	singleOf(::MarketPriceRepositoryImpl).bind<MarketPriceRepository>()
}