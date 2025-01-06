package com.example.markhetfarmerclient.core.data.local.entity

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
data class DryCoconutEntity(
	@PrimaryKey
	override val cropId: String,
	override val name: String,
	override val farmId: String,
	val isReadyToHarvest: Boolean = false,
	val variety: String? = null,
	val generalHarvestCycleInDays: Int? = null,
	val images: List<String> = emptyList<String>(),
	val isHarvested: Boolean = false,
	val isOnTree: Boolean = false,
	val isVerified: Boolean = false,
	val isWithHusk: Boolean = false,
	val isWithSemiHusk: Boolean = false,
	val numberOfNutsAvailable: Int? = null,
	val numberOfTrees: Int? = null,
	val readyToHarvestDate: String? = "",
): CropEntity(
	cropId = cropId,
	name = "Dry Coconut",
	farmId = farmId

)
