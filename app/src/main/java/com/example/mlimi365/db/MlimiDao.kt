package com.example.mlimi365.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface CropDao {
    @Query("SELECT * FROM crops")
    fun getAllCrops(): List<CropEntity>

    @Query("SELECT * FROM crops WHERE name LIKE '%' || :query || '%' OR category LIKE '%' || :query || '%' OR plantingSeason LIKE '%' || :query || '%'")
    fun searchCrops(query: String): List<CropEntity>

    @Query("SELECT * FROM crops WHERE LOWER(name) = LOWER(:name) OR LOWER(id) = LOWER(:name) LIMIT 1")
    fun getCropByName(name: String): CropEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(crops: List<CropEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertCrop(crop: CropEntity)

    @Update
    fun updateCrop(crop: CropEntity)

    @Delete
    fun deleteCrop(crop: CropEntity)

    @Query("DELETE FROM crops WHERE LOWER(id) = LOWER(:id) OR LOWER(name) = LOWER(:id)")
    fun deleteCropById(id: String)
}

@Dao
interface CalendarDao {
    @Query("SELECT * FROM calendar_months ORDER BY monthNumber ASC")
    fun getAllMonths(): List<MonthInfoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(months: List<MonthInfoEntity>)
}

@Dao
interface ReminderDao {
    @Query("SELECT * FROM reminders")
    fun getAllReminders(): List<ReminderEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertReminder(reminder: ReminderEntity)

    @Update
    fun updateReminder(reminder: ReminderEntity)

    @Delete
    fun deleteReminder(reminder: ReminderEntity)

    @Query("DELETE FROM reminders WHERE id = :id")
    fun deleteReminderById(id: String)
}
