package enp.oneroot.farmerMarketplace.core.di

import androidx.room.Room
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.BuildConfig
import enp.oneroot.farmerMarketplace.core.data.local.CropTypeManager
import enp.oneroot.farmerMarketplace.core.data.local.FarmerCoordinateManager
import enp.oneroot.farmerMarketplace.core.data.local.LastSessionManager
import enp.oneroot.farmerMarketplace.core.data.local.TokenManager
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmDao
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmerDao
import enp.oneroot.farmerMarketplace.core.data.local.database.AppDatabase
import enp.oneroot.farmerMarketplace.core.data.networking.CoreDataSource
import enp.oneroot.farmerMarketplace.core.data.networking.HttpClientFactory
import enp.oneroot.farmerMarketplace.core.data.repository.CoreRepositoryImpl
import enp.oneroot.farmerMarketplace.core.domain.CoreRepository
import enp.oneroot.farmerMarketplace.core.presentation.utils.NetworkMonitor
import io.ktor.client.engine.cio.CIO
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
	single {
		MixpanelAPI.getInstance(androidContext(), BuildConfig.MIXPANEL, false)
	}
	single {
		CleverTapAPI.setDebugLevel(CleverTapAPI.LogLevel.DEBUG)
		CleverTapAPI.getDefaultInstance(androidContext())
	}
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
			.fallbackToDestructiveMigration(true)
		.build()
	}
	single<FarmerDao> { get<AppDatabase>().farmerDao }
	single<FarmDao>{ get<AppDatabase>().farmDao }
}
