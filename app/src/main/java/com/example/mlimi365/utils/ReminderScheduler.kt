package com.example.mlimi365.utils

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.example.mlimi365.receiver.ReminderAlarmReceiver
import com.example.mlimi365.ui.screens.ReminderItem

object ReminderScheduler {

    fun scheduleReminder(context: Context, reminder: ReminderItem) {
        if (reminder.isCompleted || reminder.timestampMillis <= System.currentTimeMillis()) {
            return
        }

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, ReminderAlarmReceiver::class.java).apply {
            putExtra(ReminderAlarmReceiver.EXTRA_ID, reminder.id)
            putExtra(ReminderAlarmReceiver.EXTRA_TITLE, reminder.title)
            putExtra(ReminderAlarmReceiver.EXTRA_DATE, reminder.dateText)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            reminder.id.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                if (alarmManager.canScheduleExactAlarms()) {
                    alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        reminder.timestampMillis,
                        pendingIntent,
                    )
                } else {
                    alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        reminder.timestampMillis,
                        pendingIntent,
                    )
                }
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    reminder.timestampMillis,
                    pendingIntent,
                )
            } else {
                alarmManager.setExact(
                    AlarmManager.RTC_WAKEUP,
                    reminder.timestampMillis,
                    pendingIntent,
                )
            }
        } catch (_: SecurityException) {
            try {
                alarmManager.setAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    reminder.timestampMillis,
                    pendingIntent,
                )
            } catch (_: Exception) {
                // Ignore fallback failure
            }
        }
    }

    fun cancelReminder(context: Context, reminderId: String) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, ReminderAlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            reminderId.hashCode(),
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE,
        )
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent)
            pendingIntent.cancel()
        }
    }

    fun rescheduleAllReminders(context: Context) {
        val prefs = context.getSharedPreferences("mlimi365_reminders_prefs", Context.MODE_PRIVATE)
        val set = prefs.getStringSet("reminder_items_v2", null)
        val now = System.currentTimeMillis()

        if (set != null) {
            set.forEach { itemStr ->
                val parts = itemStr.split(":::")
                if (parts.size >= 4) {
                    val isCompleted = parts[3].toBoolean()
                    val timestamp = parts.getOrNull(4)?.toLongOrNull() ?: 0L
                    if (!isCompleted && timestamp > now) {
                        val item = ReminderItem(
                            id = parts[0],
                            title = parts[1],
                            dateText = parts[2],
                            isCompleted = isCompleted,
                            timestampMillis = timestamp,
                        )
                        scheduleReminder(context, item)
                    }
                }
            }
        } else {
            try {
                val db = com.example.mlimi365.db.MlimiDatabase.getInstance(context)
                val roomReminders = db.reminderDao().getAllReminders()
                roomReminders.forEach { entity ->
                    if (!entity.isCompleted && entity.timestampMillis > now) {
                        scheduleReminder(
                            context,
                            ReminderItem(
                                id = entity.id,
                                title = entity.title,
                                dateText = entity.dateText,
                                isCompleted = entity.isCompleted,
                                timestampMillis = entity.timestampMillis,
                            )
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
