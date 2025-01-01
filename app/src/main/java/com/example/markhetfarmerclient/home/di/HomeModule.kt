package com.example.markhetfarmerclient.home.di

import com.example.markhetfarmerclient.home.data.remote.networking.HomeDataSource
import com.example.markhetfarmerclient.home.data.repository.HomeRepositoryImpl
import com.example.markhetfarmerclient.home.domain.HomeRepository
import com.example.markhetfarmerclient.home.presentation.viewModel.HomeViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val homeModule = module{
	single{ HomeDataSource(get()) }
	singleOf(::HomeRepositoryImpl).bind<HomeRepository>()
	viewModelOf(::HomeViewModel)
}