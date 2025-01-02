package com.example.markhetfarmerclient.core.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FarmerDao {
	
	@Upsert
	suspend fun updateFarmer(farmer: FarmerEntity)
	
	@Query("SELECT * FROM farmer")
	fun getFarmerDetails(): Flow<FarmerEntity>
}