package enp.oneroot.farmerMarketplace.profile.di

import enp.oneroot.farmerMarketplace.profile.data.remote.networking.ProfileDataSource
import enp.oneroot.farmerMarketplace.profile.data.repository.ProfileRepositoryImpl
import enp.oneroot.farmerMarketplace.profile.domain.ProfileRepository
import enp.oneroot.farmerMarketplace.profile.presentation.viewModel.ProfileViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val profileModule = module{
	single{ ProfileDataSource(get()) }
	singleOf(::ProfileRepositoryImpl).bind<ProfileRepository>()
	viewModelOf(::ProfileViewModel)
}