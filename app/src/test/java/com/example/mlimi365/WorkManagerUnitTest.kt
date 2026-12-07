package com.example.mlimi365

import com.example.mlimi365.worker.WorkManagerScheduler
import org.junit.Assert.*
import org.junit.Test

class WorkManagerUnitTest {

    @Test
    fun testWorkManagerConstants() {
        val dailyWorkName = WorkManagerScheduler.DAILY_REMINDER_WORK_NAME
        val syncWorkName = WorkManagerScheduler.FIREBASE_SYNC_WORK_NAME

        assertNotNull(dailyWorkName)
        assertNotNull(syncWorkName)
        assertTrue(dailyWorkName.contains("daily"))
        assertTrue(syncWorkName.contains("firebase"))
    }
}
