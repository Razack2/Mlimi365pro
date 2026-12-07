package com.example.mlimi365

import com.example.mlimi365.model.OfflineFarmingRepository
import org.junit.Assert.*
import org.junit.Test

class LanguageManagerUnitTest {

    @Test
    fun testCropGuideContainsChichewaTranslations() {
        val maize = OfflineFarmingRepository.crops.find { it.id == "maize" }
        assertNotNull(maize)
        assertEquals("Chimanga", maize?.nameNy)
        assertTrue(maize?.plantingGuideNy?.contains("Dzalani") == true)
    }

    @Test
    fun testCalendarMonthContainsChichewaTranslations() {
        val january = OfflineFarmingRepository.calendarMonths.find { it.monthNumber == 1 }
        assertNotNull(january)
        assertEquals("Januwale", january?.monthNameNy)
        assertTrue(january?.activitiesNy?.isNotEmpty() == true)
    }
}
