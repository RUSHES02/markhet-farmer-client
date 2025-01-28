package enp.oneroot.farmerMarketplace.spalsh.di

import enp.oneroot.farmerMarketplace.spalsh.data.networking.SplashDataSource
import enp.oneroot.farmerMarketplace.spalsh.data.repository.SplashRepositoryImpl
import enp.oneroot.farmerMarketplace.spalsh.domain.SplashRepository
import enp.oneroot.farmerMarketplace.spalsh.presentation.viewModel.SplashViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val splashModule = module{
	single{ SplashDataSource(get()) }
	singleOf(::SplashRepositoryImpl).bind<SplashRepository>()
	viewModelOf(::SplashViewModel)
}