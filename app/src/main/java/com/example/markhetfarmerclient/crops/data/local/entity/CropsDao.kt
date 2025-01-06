package com.example.markhetfarmerclient.crops.data.local.entity

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.core.data.local.entity.CropEntity

@Dao
interface CropsDao {

	@Upsert
	suspend fun upsertCrop(crop: CropEntity)
	
	@Query("SELECT * FROM cropentity")
	suspend fun getAllCrops(): List<CropEntity>
	
	@Query("SELECT * FROM cropentity WHERE cropId = :cropId")
	suspend fun getCropById(cropId: String): CropEntity
	
	@Query("DELETE FROM cropentity WHERE cropId = :cropId")
	suspend fun deleteCropById(cropId: Int)
	
	@Query("DELETE FROM cropentity")
	suspend fun clearAllCrops()
}