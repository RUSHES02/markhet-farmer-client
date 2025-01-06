package com.example.markhetfarmerclient.crops.di

import com.example.markhetfarmerclient.core.data.local.database.AppDatabase
import com.example.markhetfarmerclient.crops.data.local.entity.BananaDao
import com.example.markhetfarmerclient.crops.data.local.entity.CropsDao
import com.example.markhetfarmerclient.crops.data.local.entity.DryCoconutDao
import com.example.markhetfarmerclient.crops.data.local.entity.TenderCoconutDao
import com.example.markhetfarmerclient.crops.data.local.entity.TurmericDao
import com.example.markhetfarmerclient.crops.data.remote.networking.CropsDataSource
import com.example.markhetfarmerclient.crops.data.repository.CropsRepositoryImpl
import com.example.markhetfarmerclient.crops.domain.CropsRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val cropModule = module{
	single { CropsDataSource(get()) }
	single<CropsDao> { get<AppDatabase>().cropsDao }
	singleOf(::CropsRepositoryImpl).bind<CropsRepository>()
	single<TenderCoconutDao> { get<AppDatabase>().tenderCoconutDao }
	single<DryCoconutDao> { get<AppDatabase>().dryCoconutDao }
	single<TurmericDao> { get<AppDatabase>().turmericDao }
	single<BananaDao> { get<AppDatabase>().bananaDao }
}