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
data class MaizeEntity(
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

    val generalHarvestCycleInDays: Int? = null,
    val lastHarvestDate: String? = null,
    val isImageVarified: Boolean? = false,
    val willYouDryIt: Boolean? = false,
    val acresExpected: Int? = null,
    val updatedAt: String? = null,
    val moisturePercent: Float? = null,
): CropEntity(
    cropId = cropId,
    name = "Maize",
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
