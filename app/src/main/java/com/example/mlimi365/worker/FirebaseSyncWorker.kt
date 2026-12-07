package com.example.mlimi365.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.mlimi365.db.MlimiDatabase
import com.example.mlimi365.model.FirebaseReminderRepository
import com.example.mlimi365.ui.screens.ReminderItem

class FirebaseSyncWorker(
    private val appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val db = MlimiDatabase.getInstance(appContext)
            val reminderEntities = db.reminderDao().getAllReminders()

            val reminders = reminderEntities.map { entity ->
                ReminderItem(
                    id = entity.id,
                    title = entity.title,
                    dateText = entity.dateText,
                    isCompleted = entity.isCompleted,
                    timestampMillis = entity.timestampMillis
                )
            }

            FirebaseReminderRepository.syncAllRemindersToRemote(reminders)
            FirebaseReminderRepository.syncAllCropsToRemote()
            FirebaseReminderRepository.syncAllMonthsToRemote()

            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.retry()
        }
    }
}
