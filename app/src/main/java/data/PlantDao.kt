package data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete

@Dao
interface PlantDao {
    @Insert
    suspend fun insert(plant: Plant)

    @Query("SELECT * FROM plants ORDER BY id DESC")
    suspend fun getAllPlants(): List<Plant>
    @Query("SELECT * FROM plants WHERE id = :id")
    suspend fun getPlantById(id: Int): Plant?

    @Update
    suspend fun update(plant: Plant)

    @Delete
    suspend fun delete(plant: Plant)
}