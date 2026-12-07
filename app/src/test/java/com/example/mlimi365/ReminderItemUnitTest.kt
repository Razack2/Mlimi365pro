package com.example.mlimi365

import com.example.mlimi365.receiver.ReminderAlarmReceiver
import com.example.mlimi365.ui.screens.ReminderItem
import com.example.mlimi365.utils.ReminderScheduler
import org.junit.Assert.*
import org.junit.Test

class ReminderItemUnitTest {

    @Test
    fun testReminderItemToggleCompletion() {
        val reminder = ReminderItem("1", "Water crops", "Today", false, 1700000000000L, "Maize")
        val completedReminder = reminder.copy(isCompleted = !reminder.isCompleted)
        assertTrue(completedReminder.isCompleted)
        assertEquals("Maize", completedReminder.relatedCrop)

        val uncompletedReminder = completedReminder.copy(isCompleted = !completedReminder.isCompleted)
        assertFalse(uncompletedReminder.isCompleted)
    }

    @Test
    fun testReminderAlarmReceiverExtras() {
        assertEquals("reminder_id", ReminderAlarmReceiver.EXTRA_ID)
        assertEquals("reminder_title", ReminderAlarmReceiver.EXTRA_TITLE)
        assertEquals("reminder_date", ReminderAlarmReceiver.EXTRA_DATE)
        assertNotNull(ReminderScheduler::class.java)
    }
}
