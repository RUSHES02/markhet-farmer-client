package enp.oneroot.farmerMarketplace.core.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmDao
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmerDao
import enp.oneroot.farmerMarketplace.core.data.local.entity.FarmEntity
import enp.oneroot.farmerMarketplace.core.data.local.entity.FarmerEntity
import enp.oneroot.farmerMarketplace.core.data.local.mapper.Converters
import enp.oneroot.farmerMarketplace.crops.data.local.dao.BananaDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.CropsDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.DryCoconutDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.MaizeDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.SunflowerDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.TenderCoconutDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.TurmericDao
import enp.oneroot.farmerMarketplace.crops.data.local.entity.BananaEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.CropEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.DryCoconutEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.MaizeEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.SunflowerEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.TenderCoconutEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.TurmericEntity


@Database(
	entities = [
		FarmerEntity::class,
		FarmEntity::class,
		CropEntity::class,
		TenderCoconutEntity::class,
		DryCoconutEntity::class,
		TurmericEntity::class,
		BananaEntity::class,
		MaizeEntity::class,
		SunflowerEntity::class
	],
	version = 2
)
@TypeConverters(Converters::class)
abstract class AppDatabase: RoomDatabase() {
	
	abstract val farmerDao: FarmerDao
	abstract val cropsDao: CropsDao
	abstract val tenderCoconutDao: TenderCoconutDao
	abstract val dryCoconutDao: DryCoconutDao
	abstract val turmericDao: TurmericDao
	abstract val bananaDao: BananaDao
	abstract val maizeDao: MaizeDao
	abstract val sunflowerDao: SunflowerDao
	abstract val farmDao: FarmDao
}