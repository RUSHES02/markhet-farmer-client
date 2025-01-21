package enp.oneroot.farmerMarketplace.authentication.di

import enp.oneroot.farmerMarketplace.authentication.data.remote.networking.AuthDataSource
import enp.oneroot.farmerMarketplace.authentication.data.repository.AuthenticationRepositoryImpl
import enp.oneroot.farmerMarketplace.authentication.domain.AuthenticationRepository
import enp.oneroot.farmerMarketplace.authentication.presentation.viewModel.AuthenticationViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val authModule = module{
	single { AuthDataSource(get()) }
	singleOf(::AuthenticationRepositoryImpl).bind<AuthenticationRepository>()
	viewModelOf(::AuthenticationViewModel)
}