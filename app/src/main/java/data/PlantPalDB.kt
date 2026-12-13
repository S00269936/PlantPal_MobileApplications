package data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Plant::class],
    version = 1,
    exportSchema = false
)
abstract class PlantPalDB : RoomDatabase() {
    abstract fun plantDao(): PlantDao

    companion object {
        @Volatile
        private var INSTANCE: PlantPalDB? = null

        fun getDatabase(context: Context): PlantPalDB {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PlantPalDB::class.java,
                    "plant_database"
                ).build().also {
                    INSTANCE = it
                }
            }
        }
    }
}