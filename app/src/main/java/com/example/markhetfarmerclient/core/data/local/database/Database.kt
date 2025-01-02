package com.example.markhetfarmerclient.core.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.markhetfarmerclient.core.data.local.dao.FarmerDao
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import com.example.markhetfarmerclient.core.data.local.mapper.Converters
import com.example.markhetfarmerclient.priceControl.data.local.dao.PriceDao
import com.example.markhetfarmerclient.priceControl.data.local.entity.PriceEntity

@Database(
	entities = [FarmerEntity::class],
	version = 1
)
@TypeConverters(Converters::class)
abstract class AppDatabase: RoomDatabase() {
	
	abstract val farmerDao: FarmerDao
}