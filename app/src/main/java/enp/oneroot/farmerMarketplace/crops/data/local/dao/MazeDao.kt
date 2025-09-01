package enp.oneroot.farmerMarketplace.crops.data.local.dao

import androidx.room.Query
import androidx.room.Upsert
import enp.oneroot.farmerMarketplace.crops.data.local.entity.MazeEntity

interface MazeDao {
    @Upsert
    suspend fun upsertMaze(maze: MazeEntity)

    @Query("SELECT * FROM mazeentity WHERE cropId = :cropId")
    suspend fun getMazeById(cropId: String): MazeEntity

    @Query("DELETE FROM mazeentity WHERE cropId = :cropId")
    suspend fun deleteMazeById(cropId: String)
}