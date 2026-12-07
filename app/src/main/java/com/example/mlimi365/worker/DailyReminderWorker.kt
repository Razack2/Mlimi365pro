package com.example.mlimi365.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.mlimi365.db.MlimiDatabase
import com.example.mlimi365.utils.NotificationHelper

class DailyReminderWorker(
    private val appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val db = MlimiDatabase.getInstance(appContext)
            val reminders = db.reminderDao().getAllReminders()

            val activeReminder = reminders.firstOrNull { !it.isCompleted && it.dateText.contains("Today", ignoreCase = true) }
                ?: reminders.firstOrNull { !it.isCompleted }

            if (activeReminder != null) {
                NotificationHelper.showReminderNotification(
                    appContext,
                    "Daily Farming Reminder",
                    "${activeReminder.title} (${activeReminder.dateText})"
                )
            }

            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.retry()
        }
    }
}
