package com.example.markhetfarmerclient.crops.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.crops.data.local.entity.CropEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CropsDao {

	@Upsert
	suspend fun upsertCrop(crop: CropEntity)
	
	@Query("SELECT * FROM cropentity")
	fun getAllCrops(): Flow<List<CropEntity>>
	
	@Query("SELECT * FROM cropentity WHERE cropId = :cropId")
	suspend fun getCropById(cropId: String): CropEntity
	
	@Query("DELETE FROM cropentity WHERE cropId = :cropId")
	suspend fun deleteCropById(cropId: String)
	
	@Query("DELETE FROM cropentity")
	suspend fun clearAllCrops()
	
	@Query("UPDATE cropentity SET isReadyToHarvest = :isReadyToHarvest WHERE cropId = :cropId")
	suspend fun updateIsReadyToHarvest(cropId: String, isReadyToHarvest: Boolean)
}