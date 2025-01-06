package com.example.markhetfarmerclient.crops.data.local.entity

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.core.data.local.entity.DryCoconutEntity

@Dao
interface DryCoconutDao {
	
	@Upsert
	suspend fun upsertDryCoconut(tenderCoconut: DryCoconutEntity)
	
	@Query("SELECT * FROM drycoconutentity WHERE cropId = :cropId")
	suspend fun getDryCoconutById(cropId: String): DryCoconutEntity
}