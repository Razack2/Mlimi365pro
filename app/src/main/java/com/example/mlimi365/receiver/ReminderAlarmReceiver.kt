package com.example.mlimi365.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.mlimi365.utils.NotificationHelper

class ReminderAlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val title = intent.getStringExtra(EXTRA_TITLE) ?: "Farming Reminder"
        val dateText = intent.getStringExtra(EXTRA_DATE) ?: "Scheduled time"

        NotificationHelper.showReminderNotification(
            context = context,
            title = "Farming Reminder: $title",
            message = "It's time: $title ($dateText)",
        )
    }

    companion object {
        const val EXTRA_ID = "reminder_id"
        const val EXTRA_TITLE = "reminder_title"
        const val EXTRA_DATE = "reminder_date"
    }
}
