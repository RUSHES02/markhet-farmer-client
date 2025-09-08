package enp.oneroot.farmerMarketplace.crops.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import enp.oneroot.farmerMarketplace.crops.data.local.entity.SunflowerEntity

@Dao
interface SunflowerDao {
    @Upsert
    suspend fun upsertSunflower(sunflower: SunflowerEntity)

    @Query("SELECT * FROM sunflowerentity WHERE cropId = :cropId")
    suspend fun getSunflowerById(cropId: String): SunflowerEntity

    @Query("DELETE FROM sunflowerentity WHERE cropId = :cropId")
    suspend fun deleteSunflowerById(cropId: String)
}