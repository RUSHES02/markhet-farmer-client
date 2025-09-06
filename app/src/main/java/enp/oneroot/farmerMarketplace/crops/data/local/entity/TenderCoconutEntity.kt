package enp.oneroot.farmerMarketplace.crops.data.local.entity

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
data class TenderCoconutEntity(
	@PrimaryKey
	override val cropId: String,
	override val name: String,
	override val farmId: String,
	override val isReadyToHarvest: Boolean = false,
	override val nextHarvestDate: String? = null,
	override val variety: String? = null,
	override val score: Int = 0,
	override val distance: Double = 0.0,
	override val isVerified: Boolean = true,
	override val isPremium: Boolean = false,
	override val measure: String? = null,
	override val price: Int? = null,
	override val quantity: Float? = null,
	override val longitude: Double? = null,
	override val latitude: Double? = null,
	override val createdAt: String? = null,
	override val images: List<String> = emptyList(),

	val ageOfTree: Int? = null,
	val chutePercentage: Int? = null,
	val generalHarvestCycleInDays: Int? = null,
	val heightOfTree: Int? = null,
	val isCropVerified: Boolean = false,
	val lastHarvestDate: String? = null,
	val numberOfNuts: Int? = null,
	val numberOfTrees: Int? = null,
	val nutsFromLastHarvest: Int? = null,
	val hasSpots: Boolean? = null,
): CropEntity(
	cropId = cropId,
	name = "Tender Coconut",
	farmId = farmId,
	isReadyToHarvest = isReadyToHarvest,
	variety = variety,
	score = score,
	distance = distance,
	isVerified = isVerified,
	isPremium = isPremium,
	measure = measure,
	price = price,
	quantity = quantity,
	latitude = latitude,
	longitude = longitude,
	createdAt = createdAt,
	images = images,
	nextHarvestDate = nextHarvestDate
)
