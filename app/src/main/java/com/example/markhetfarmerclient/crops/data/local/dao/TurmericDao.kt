package com.example.markhetfarmerclient.crops.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetfarmerclient.crops.data.local.entity.TurmericEntity

@Dao
interface TurmericDao {
	
	@Upsert
	suspend fun upsertTurmeric(turmeric: TurmericEntity)
	
	@Query("SELECT * FROM turmericentity WHERE cropId = :cropId")
	suspend fun getTurmericById(cropId: String): TurmericEntity
	
	@Query("DELETE FROM turmericentity WHERE cropId = :cropId")
	suspend fun deleteTurmericById(cropId: String)
}