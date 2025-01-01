package com.example.markhetfarmerclient.spalsh.di

import com.example.markhetfarmerclient.spalsh.data.networking.SplashDataSource
import com.example.markhetfarmerclient.spalsh.data.repository.SplashRepositoryImpl
import com.example.markhetfarmerclient.spalsh.domain.SplashRepository
import com.example.markhetfarmerclient.spalsh.presentation.viewModel.SplashViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val splashModule = module{
	single{ SplashDataSource(get()) }
	singleOf(::SplashRepositoryImpl).bind<SplashRepository>()
	viewModelOf(::SplashViewModel)
}