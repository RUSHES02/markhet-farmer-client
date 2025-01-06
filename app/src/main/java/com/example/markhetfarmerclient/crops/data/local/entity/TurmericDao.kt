package com.example.markhetfarmerclient.crops.data.local.entity

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.core.data.local.entity.TurmericEntity

@Dao
interface TurmericDao {
	
	@Upsert
	suspend fun upsertTurmeric(tenderCoconut: TurmericEntity)
	
	@Query("SELECT * FROM turmericentity WHERE cropId = :cropId")
	suspend fun getTurmericById(cropId: String): TurmericEntity
}