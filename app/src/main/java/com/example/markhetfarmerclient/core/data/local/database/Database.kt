package com.example.markhetfarmerclient.core.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.markhetfarmerclient.core.data.local.dao.FarmerDao
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import com.example.markhetfarmerclient.priceControl.data.local.dao.PriceDao
import com.example.markhetfarmerclient.priceControl.data.local.entity.PriceEntity

@Database(
	entities = [FarmerEntity::class, PriceEntity:: class],
	version = 1
)
abstract class AppDatabase: RoomDatabase() {
	
	abstract val farmerDao: FarmerDao
	
	abstract val priceDao: PriceDao
}