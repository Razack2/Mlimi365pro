package com.example.mlimi365.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calendar_months")
data class MonthInfoEntity(
    @PrimaryKey val monthNumber: Int,
    val monthName: String,
    val periodTitle: String,
    val seasonType: String,
    val description: String,
    val activitiesJson: String,
    val suitableCropsJson: String
)
