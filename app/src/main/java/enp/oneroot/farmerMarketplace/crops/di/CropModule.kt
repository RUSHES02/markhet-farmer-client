package enp.oneroot.farmerMarketplace.crops.di

import enp.oneroot.farmerMarketplace.core.data.local.database.AppDatabase
import enp.oneroot.farmerMarketplace.crops.data.local.dao.BananaDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.CropsDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.DryCoconutDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.MaizeDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.SunflowerDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.TenderCoconutDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.TurmericDao
import enp.oneroot.farmerMarketplace.crops.data.remote.networking.CropsDataSource
import enp.oneroot.farmerMarketplace.crops.data.repository.CropsRepositoryImpl
import enp.oneroot.farmerMarketplace.crops.domain.CropsRepository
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
	single<MaizeDao>{ get<AppDatabase>().maizeDao }
	single<SunflowerDao>{ get<AppDatabase>().sunflowerDao }
}