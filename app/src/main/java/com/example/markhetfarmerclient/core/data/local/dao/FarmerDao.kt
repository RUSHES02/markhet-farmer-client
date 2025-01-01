package com.example.markhetfarmerclient.core.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FarmerDao {
	
	@Upsert
	suspend fun updateFarmer(buyer: FarmerEntity)
	
	@Query("SELECT * FROM buyerentity")
	fun getFarmerDetails(): Flow<FarmerEntity>
}