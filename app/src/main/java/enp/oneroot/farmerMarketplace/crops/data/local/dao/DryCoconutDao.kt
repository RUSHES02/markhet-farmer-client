package enp.oneroot.farmerMarketplace.crops.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import enp.oneroot.farmerMarketplace.crops.data.local.entity.DryCoconutEntity

@Dao
interface DryCoconutDao {
	
	@Upsert
	suspend fun upsertDryCoconut(dryCoconut: DryCoconutEntity)
	
	@Query("SELECT * FROM drycoconutentity WHERE cropId = :cropId")
	suspend fun getDryCoconutById(cropId: String): DryCoconutEntity
	
	@Query("DELETE FROM drycoconutentity WHERE cropId = :cropId")
	suspend fun deleteDryCoconutById(cropId: String)
}