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
data class TurmericEntity(
	@PrimaryKey
	override val cropId: String,
	override val name: String,
	override val farmId: String,
	override val isReadyToHarvest: Boolean = false,
	val variety: String? = null,
	val bulbQuantity: Double? = null,
	val fingerQuantity: Double? = null,
	val totalQuantity: Double? = null,
	val images: List<String>? = null,
	val polishType: String? = null,
	val turmericType: String? = null,
	val region: String? = null,
	val isVerified: Boolean = false,
	val generalHarvestCycleInDays: Int? = null,
	val nextHarvestDate: String? = null,
	val price: Int? = null,
): CropEntity(
	cropId = cropId,
	name = "Turmeric",
	farmId = farmId,
	isReadyToHarvest = isReadyToHarvest
)
