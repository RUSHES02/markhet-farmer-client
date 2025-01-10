package com.example.markhetfarmerclient.crops.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.crops.data.local.entity.BananaEntity

@Dao
interface BananaDao {
	
	@Upsert
	suspend fun upsertBanana(banana: BananaEntity)
	
	@Query("SELECT * FROM bananaentity WHERE cropId = :cropId")
	suspend fun getBananaById(cropId: String): BananaEntity
	
	@Query("DELETE FROM bananaentity WHERE cropId = :cropId")
	suspend fun deleteBananaById(cropId: String)
}