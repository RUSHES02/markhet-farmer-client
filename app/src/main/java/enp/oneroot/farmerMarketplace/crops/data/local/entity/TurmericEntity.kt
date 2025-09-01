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
data class TurmericEntity(
	@PrimaryKey
	override val cropId: String,
	override val name: String,
	override val farmId: String,
	override val isReadyToHarvest: Boolean = false,

	override val variety: String? = null,
	override val score: Int = 0,
	override val distance: Double = 0.0,
	override val isVerified: Boolean = true,
	override val isPremium: Boolean = false,
	override val measure: String? = null,
	override val price: Int? = null,
	override val quantity: Int? = null,
	override val createdAt: String? = null,
	override val images: List<String> = emptyList(),
	override val latitude: Double? = null,
	override val longitude: Double? = null,

	val bulbQuantity: Double? = null,
	val fingerQuantity: Double? = null,
	val totalQuantity: Double? = null,
	val polishType: String? = null,
	val turmericType: String? = null,
	val region: String? = null,
	val generalHarvestCycleInDays: Int? = null,
	val nextHarvestDate: String? = null,
): CropEntity(
	cropId = cropId,
	name = "Turmeric",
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
	images = images
)
