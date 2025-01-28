package enp.oneroot.farmerMarketplace.calls.di

import enp.oneroot.farmerMarketplace.calls.data.remote.networking.CallDataSource
import enp.oneroot.farmerMarketplace.calls.data.repository.CallsRepositoryImpl
import enp.oneroot.farmerMarketplace.calls.domain.CallsRepository
import enp.oneroot.farmerMarketplace.calls.presentation.viewModel.CallsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val callsModule = module {
	single { CallDataSource(get()) }
	singleOf(::CallsRepositoryImpl).bind<CallsRepository>()
	viewModelOf(::CallsViewModel)
}