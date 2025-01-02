package com.example.markhetfarmerclient.priceControl.di

import com.example.markhetfarmerclient.priceControl.data.remote.networking.PriceDataSource
import com.example.markhetfarmerclient.priceControl.data.repository.PriceRepositoryImpl
import com.example.markhetfarmerclient.priceControl.domain.PriceRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val priceModule = module{
	single { PriceDataSource(get()) }
	singleOf(::PriceRepositoryImpl).bind<PriceRepository>()
}