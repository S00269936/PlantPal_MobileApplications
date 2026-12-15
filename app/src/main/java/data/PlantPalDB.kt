package data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

//migrations
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [Plant::class],
    version = 3, //update every time we make changes to db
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
                ).addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .build().also {
                    INSTANCE = it
                }
            }
        }
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                //add lastWatered row without deleting any existing plants
                db.execSQL("ALTER TABLE plants ADD COLUMN lastWatered INTEGER NOT NULL DEFAULT 0")
            }
        }
        //adds photo path to the plants table
        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE plants ADD COLUMN photoPath TEXT")
            }
        }
    }
}