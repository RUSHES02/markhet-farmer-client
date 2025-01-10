package com.example.markhetfarmerclient.crops.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.crops.data.local.entity.TenderCoconutEntity

@Dao
interface TenderCoconutDao {
	
	@Upsert
	suspend fun upsertTenderCoconut(tenderCoconut: TenderCoconutEntity)
	
	@Query("SELECT * FROM tendercoconutentity WHERE cropId = :cropId")
	suspend fun getTenderCoconutById(cropId: String): TenderCoconutEntity
	
	@Query("DELETE FROM tendercoconutentity WHERE cropId = :cropId")
	suspend fun deleteTenderCoconutById(cropId: String)
}