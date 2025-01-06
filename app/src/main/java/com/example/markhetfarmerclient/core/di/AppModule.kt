package com.example.markhetfarmerclient.core.di

import androidx.room.Room
import com.example.markhetfarmerclient.core.domain.CoreRepository
import com.example.markhetfarmerclient.core.data.local.FarmerCoordinateManager
import com.example.markhetfarmerclient.core.data.local.LastSessionManager
import com.example.markhetfarmerclient.core.data.local.CropTypeManager
import com.example.markhetfarmerclient.core.data.local.TokenManager
import com.example.markhetfarmerclient.core.data.local.dao.BananaDao
import com.example.markhetfarmerclient.core.data.local.dao.CropsDao
import com.example.markhetfarmerclient.core.data.local.dao.DryCoconutDao
import com.example.markhetfarmerclient.core.data.local.dao.FarmDao
import com.example.markhetfarmerclient.core.data.local.dao.FarmerDao
import com.example.markhetfarmerclient.core.data.local.dao.TenderCoconutDao
import com.example.markhetfarmerclient.core.data.local.dao.TurmericDao
import com.example.markhetfarmerclient.core.data.local.database.AppDatabase
import com.example.markhetfarmerclient.core.data.networking.CoreDataSource
import com.example.markhetfarmerclient.core.data.networking.HttpClientFactory
import com.example.markhetfarmerclient.core.data.repository.CoreRepositoryImpl
import com.example.markhetfarmerclient.core.presentation.utils.NetworkMonitor
import io.ktor.client.engine.cio.CIO
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
	singleOf(::TokenManager)
	singleOf(::CropTypeManager)
	singleOf(::LastSessionManager)
	singleOf(::FarmerCoordinateManager)
	single { HttpClientFactory.create(CIO.create(), get()) }
	single { CoreDataSource(get()) }
	singleOf(::CoreRepositoryImpl).bind<CoreRepository>()
	singleOf(::NetworkMonitor)
	single<AppDatabase>{
		Room.databaseBuilder(
			get(),
			AppDatabase::class.java,
			"app_database"
		)
		.fallbackToDestructiveMigration()
		.build()
	}
	single<FarmerDao> { get<AppDatabase>().farmerDao }
	single<CropsDao> { get<AppDatabase>().cropsDao }
	single<TenderCoconutDao> { get<AppDatabase>().tenderCoconutDao }
	single<DryCoconutDao> { get<AppDatabase>().dryCoconutDao }
	single<TurmericDao> { get<AppDatabase>().turmericDao }
	single<BananaDao> { get<AppDatabase>().bananaDao }
	single<FarmDao>{ get<AppDatabase>().farmDao }
}
