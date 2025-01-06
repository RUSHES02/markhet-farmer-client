package com.example.markhetfarmerclient.core.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
	tableName = "tender_coconut",
	foreignKeys = [ForeignKey(
		entity = CropEntity::class,
		parentColumns = ["cropId"],
		childColumns = ["cropId"],
		onDelete = ForeignKey.CASCADE
	)]
)
data class TenderCoconutEntity(
	@PrimaryKey
	override val cropId: String,
	override val name: String,
	val isReadyToHarvest: Boolean = false,
	val variety: String? = null,
	val ageOfTree: Int? = null,
	val chutePercentage: Int? = null,
	val generalHarvestCycleInDays: Int? = null,
	val heightOfTree: Int? = null,
	val images: List<String>? = emptyList<String>(),
	val isCropVerified: Boolean = false,
	val lastHarvestDate: String? = null,
	val nextHarvestDate: String? = null,
	val numberOfNuts: Int? = null,
	val numberOfTrees: Int? = null,
	val nutsFromLastHarvest: Int? = null,
): CropEntity(cropId, name = "Tender Coconut")
