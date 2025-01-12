package com.example.markhetfarmerclient.crops.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
	foreignKeys = [ForeignKey(
		entity = CropEntity::class,
		parentColumns = ["cropId"],
		childColumns = ["cropId"],
		onDelete = ForeignKey.CASCADE
	)]
)
data class BananaEntity(
	@PrimaryKey
	override val cropId: String,
	override val name: String,
	override val farmId: String,
	override val isReadyToHarvest: Boolean = false,
	val variety: String? = null,
	val cutCount: Int? = null,
	val cutType: String? = null,
	val generalHarvestCycleInDays: Int? = null,
	val isVerified: Boolean = false,
	val numberOfTrees: Int? = null,
	val numberOfTreesRTH: Int? = null,
	val nextHarvestDate: String? = null,
	val tarShape: String? = null,
	val tarWeight: Double? = null,
	val price: Int? = null,
): CropEntity(
	cropId = cropId,
	name = "Banana",
	farmId = farmId,
	isReadyToHarvest = isReadyToHarvest
)