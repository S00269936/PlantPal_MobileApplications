package data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plants")
data class Plant(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val species: String,
    val location: String,
    val wateringInterval: Int,
    val lastWatered: Long = 0L,
    //long stores the date in milliseconds
    //0L means no recorded date
    val photoPath: String? = null
)