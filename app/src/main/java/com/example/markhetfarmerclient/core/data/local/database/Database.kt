package com.example.markhetfarmerclient.core.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.markhetfarmerclient.core.data.local.dao.FarmDao
import com.example.markhetfarmerclient.core.data.local.dao.FarmerDao
import com.example.markhetfarmerclient.core.data.local.entity.BananaEntity
import com.example.markhetfarmerclient.core.data.local.entity.CropEntity
import com.example.markhetfarmerclient.core.data.local.entity.DryCoconutEntity
import com.example.markhetfarmerclient.core.data.local.entity.FarmEntity
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import com.example.markhetfarmerclient.core.data.local.entity.TenderCoconutEntity
import com.example.markhetfarmerclient.core.data.local.entity.TurmericEntity
import com.example.markhetfarmerclient.core.data.local.mapper.Converters
import com.example.markhetfarmerclient.crops.data.local.entity.BananaDao
import com.example.markhetfarmerclient.crops.data.local.entity.CropsDao
import com.example.markhetfarmerclient.crops.data.local.entity.DryCoconutDao
import com.example.markhetfarmerclient.crops.data.local.entity.TenderCoconutDao
import com.example.markhetfarmerclient.crops.data.local.entity.TurmericDao

@Database(
	entities = [
		FarmerEntity::class,
		FarmEntity::class,
		CropEntity::class,
		TenderCoconutEntity::class,
		DryCoconutEntity::class,
		TurmericEntity::class,
		BananaEntity::class
	],
	version = 1
)
@TypeConverters(Converters::class)
abstract class AppDatabase: RoomDatabase() {
	
	abstract val farmerDao: FarmerDao
	abstract val cropsDao: CropsDao
	abstract val tenderCoconutDao: TenderCoconutDao
	abstract val dryCoconutDao: DryCoconutDao
	abstract val turmericDao: TurmericDao
	abstract val bananaDao: BananaDao
	abstract val farmDao: FarmDao
}