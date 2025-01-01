package com.example.markhetfarmerclient.profile.di

import com.example.markhetfarmerclient.profile.data.remote.networking.ProfileDataSource
import com.example.markhetfarmerclient.profile.data.repository.ProfileRepositoryImpl
import com.example.markhetfarmerclient.profile.domain.ProfileRepository
import com.example.markhetfarmerclient.profile.presentation.viewModel.ProfileViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val profileModule = module{
	single{ ProfileDataSource(get()) }
	singleOf(::ProfileRepositoryImpl).bind<ProfileRepository>()
	viewModelOf(::ProfileViewModel)
}