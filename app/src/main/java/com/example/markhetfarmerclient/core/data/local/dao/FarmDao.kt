package com.example.markhetfarmerclient.core.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.core.data.local.entity.FarmEntity

@Dao
interface FarmDao {
	
	@Upsert
	suspend fun upsertFarm(farmEntity: FarmEntity)
	
	@Query("SELECT * FROM farmentity")
	suspend fun getFarms(): List<FarmEntity>
}