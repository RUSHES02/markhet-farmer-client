package com.example.markhetfarmerclient.crops.data.local.entity

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.core.data.local.entity.BananaEntity

@Dao
interface BananaDao {
	
	@Upsert
	suspend fun upsertBanana(tenderCoconut: BananaEntity)
	
	@Query("SELECT * FROM bananaentity WHERE cropId = :cropId")
	suspend fun getBananaById(cropId: String): BananaEntity
}