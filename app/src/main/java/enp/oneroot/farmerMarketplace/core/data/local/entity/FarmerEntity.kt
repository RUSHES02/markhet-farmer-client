package enp.oneroot.farmerMarketplace.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farmer")
data class FarmerEntity (
	@PrimaryKey
	val farmerId: String,
	val district: String,
	val isVerified: Boolean,
	val language: String,
	val mobileNumber: String,
	val name: String,
	val pincode: String,
	val taluk: String,
	val farmId: String,
	val village: String,
	val selectedCrops: List<String>,
	val extraCrops: List<String> = emptyList(),
)