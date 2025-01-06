package com.example.markhetfarmerclient.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Crops")
open class CropEntity(
	@PrimaryKey
	open val cropId: String,
	open val name: String,
)
