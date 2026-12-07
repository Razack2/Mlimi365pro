package com.example.mlimi365.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.mlimi365.model.OfflineFarmingRepository

@Database(
    entities = [CropEntity::class, MonthInfoEntity::class, ReminderEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MlimiDatabase : RoomDatabase() {

    abstract fun cropDao(): CropDao
    abstract fun calendarDao(): CalendarDao
    abstract fun reminderDao(): ReminderDao

    companion object {
        @Volatile
        private var INSTANCE: MlimiDatabase? = null

        fun getInstance(context: Context): MlimiDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MlimiDatabase::class.java,
                    "mlimi365_database"
                )
                .fallbackToDestructiveMigration()
                .allowMainThreadQueries()
                .build()

                prepopulateDatabaseIfEmpty(instance)

                INSTANCE = instance
                instance
            }
        }

        private fun prepopulateDatabaseIfEmpty(db: MlimiDatabase) {
            if (db.cropDao().getAllCrops().isEmpty()) {
                val cropEntities = OfflineFarmingRepository.crops.map { crop ->
                    CropEntity(
                        id = crop.id,
                        name = crop.name,
                        emoji = crop.emoji,
                        category = crop.category,
                        plantingSeason = crop.plantingSeason,
                        plantingGuide = crop.plantingGuide,
                        spacing = crop.spacing,
                        fertilizer = crop.fertilizer,
                        weeding = crop.weeding,
                        harvesting = crop.harvesting
                    )
                }
                db.cropDao().insertAll(cropEntities)
            }

            if (db.calendarDao().getAllMonths().isEmpty()) {
                val monthEntities = OfflineFarmingRepository.calendarMonths.map { month ->
                    MonthInfoEntity(
                        monthNumber = month.monthNumber,
                        monthName = month.monthName,
                        periodTitle = month.periodTitle,
                        seasonType = month.seasonType,
                        description = month.description,
                        activitiesJson = month.activities.joinToString(";;;"),
                        suitableCropsJson = month.suitableCrops.joinToString(";;;")
                    )
                }
                db.calendarDao().insertAll(monthEntities)
            }
        }
    }
}
