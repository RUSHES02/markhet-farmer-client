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
data class BananaEntity(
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

	val cutCount: Int? = null,
	val cutType: String? = null,
	val generalHarvestCycleInDays: Int? = null,
	val numberOfTrees: Int? = null,
	val numberOfTreesRTH: Int? = null,
	val tarShape: String? = null,
	val tarWeight: Float? = null,
): CropEntity(
	cropId = cropId,
	name = "Banana",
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
	longitude = longitude,
	latitude = latitude,
	createdAt = createdAt,
	images = images,
	nextHarvestDate = nextHarvestDate
)