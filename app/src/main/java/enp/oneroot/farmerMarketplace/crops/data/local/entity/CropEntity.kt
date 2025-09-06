package enp.oneroot.farmerMarketplace.crops.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import enp.oneroot.farmerMarketplace.core.data.local.entity.FarmEntity

@Entity(
	foreignKeys = [ForeignKey(
		entity = FarmEntity::class,
		parentColumns = ["farmId"],
		childColumns = ["farmId"],
		onDelete = ForeignKey.CASCADE
	)]
)
open class CropEntity(
	@PrimaryKey
	open val cropId: String,
	open val name: String,
	open val farmId: String,
	open val isReadyToHarvest: Boolean,
	open val variety: String? = null,
	open val score: Int = 0,
	open val distance: Double = 0.0,
	open val isVerified: Boolean = true,
	open val isPremium: Boolean = false,
	open val measure: String? = null,
	open val price: Int? = null,
	open val quantity: Float? = null,
	open val latitude: Double? = null,
	open val longitude: Double? = null,
	open val createdAt: String? = null,
	open val images: List<String> = emptyList(),

	open val nextHarvestDate: String?,
)