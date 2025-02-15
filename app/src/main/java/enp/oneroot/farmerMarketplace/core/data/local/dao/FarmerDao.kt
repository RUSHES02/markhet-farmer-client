package enp.oneroot.farmerMarketplace.core.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import enp.oneroot.farmerMarketplace.core.data.local.entity.FarmerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FarmerDao {
	
	@Upsert
	suspend fun updateFarmer(farmer: FarmerEntity)
	
	@Query("SELECT * FROM farmer")
	fun getFarmerDetails(): Flow<FarmerEntity>
	
	@Query("UPDATE farmer SET extraCrops = :extraCrops WHERE farmerId = :farmerId")
	suspend fun updateExtraCrops(farmerId: String, extraCrops: List<String>)
	
	@Query("DELETE FROM farmer")
	suspend fun deleteFarmer()
}