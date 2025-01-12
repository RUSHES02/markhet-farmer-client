package com.example.markhetfarmerclient.crops.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.markhetfarmerclient.core.data.local.entity.FarmEntity

@Entity(
	foreignKeys = [ForeignKey(
		entity = FarmEntity::class,
		parentColumns = ["farmId"],
		childColumns = ["farmId"],
		onDelete = ForeignKey.CASCADE
	)]
)
open class CropEntity(
	@PrimaryKey
	open val cropId: String,
	open val name: String,
	open val farmId: String,
	open val isReadyToHarvest: Boolean,
)