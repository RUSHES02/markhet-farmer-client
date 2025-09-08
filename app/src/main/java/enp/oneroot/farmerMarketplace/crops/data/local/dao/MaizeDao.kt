package enp.oneroot.farmerMarketplace.crops.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import enp.oneroot.farmerMarketplace.crops.data.local.entity.MaizeEntity

@Dao
interface MaizeDao {
    @Upsert
    suspend fun upsertMaze(maze: MaizeEntity)

    @Query("SELECT * FROM maizeentity WHERE cropId = :cropId")
    suspend fun getMazeById(cropId: String): MaizeEntity

    @Query("DELETE FROM maizeentity WHERE cropId = :cropId")
    suspend fun deleteMazeById(cropId: String)
}