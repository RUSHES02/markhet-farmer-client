package com.example.markhetfarmerclient.crops.data.local.entity

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.core.data.local.entity.TenderCoconutEntity

@Dao
interface TenderCoconutDao {
	
	@Upsert
	suspend fun upsertTenderCoconut(tenderCoconut: TenderCoconutEntity)
	
	@Query("SELECT * FROM tendercoconutentity WHERE cropId = :cropId")
	suspend fun getTenderCoconutById(cropId: String): TenderCoconutEntity
}