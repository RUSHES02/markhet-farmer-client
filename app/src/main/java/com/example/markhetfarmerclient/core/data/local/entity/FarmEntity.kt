package com.example.markhetfarmerclient.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class FarmEntity(
	@PrimaryKey
	val farmId: String,
	val latitude: Double,
	val longitude: Double,
	val district: String,
	val isVerified: Boolean,
	val taluk: String,
	val village: String,
)
