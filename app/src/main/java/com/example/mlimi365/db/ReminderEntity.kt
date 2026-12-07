package com.example.mlimi365.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val title: String,
    val dateText: String,
    val isCompleted: Boolean,
    val timestampMillis: Long = 0L,
    val relatedCrop: String = ""
)
