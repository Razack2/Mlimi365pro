package com.example.mlimi365

import com.example.mlimi365.db.CropEntity
import com.example.mlimi365.db.MlimiDatabase
import com.example.mlimi365.db.MonthInfoEntity
import com.example.mlimi365.db.ReminderEntity
import org.junit.Assert.*
import org.junit.Test

class RoomDatabaseUnitTest {

    @Test
    fun testCropEntityCreation() {
        val crop = CropEntity(
            id = "maize",
            name = "Maize",
            emoji = "🌽",
            category = "Cereals",
            plantingSeason = "Nov-Dec",
            plantingGuide = "Plant 2-3 seeds",
            spacing = "75cm x 25cm",
            fertilizer = "NPK & Urea",
            weeding = "2-3 weeks",
            harvesting = "When husks are dry"
        )

        assertEquals("maize", crop.id)
        assertEquals("Maize", crop.name)
        assertEquals("Cereals", crop.category)
        assertNotNull(MlimiDatabase::class.java)
    }

    @Test
    fun testMonthInfoEntityCreation() {
        val month = MonthInfoEntity(
            monthNumber = 1,
            monthName = "January",
            periodTitle = "Rainy Season",
            seasonType = "Rainy",
            description = "Peak rainfall",
            activitiesJson = "Weeding;;;Top-dressing",
            suitableCropsJson = "Maize;;;Beans"
        )

        assertEquals(1, month.monthNumber)
        assertEquals("January", month.monthName)
        assertTrue(month.activitiesJson.contains("Weeding"))
    }

    @Test
    fun testReminderEntityCreation() {
        val reminder = ReminderEntity(
            id = "rem_1",
            title = "Apply fertilizer",
            dateText = "Today",
            isCompleted = false,
            timestampMillis = 1700000000000L,
            relatedCrop = "Maize"
        )

        assertEquals("rem_1", reminder.id)
        assertFalse(reminder.isCompleted)
        assertEquals("Maize", reminder.relatedCrop)
    }
}
