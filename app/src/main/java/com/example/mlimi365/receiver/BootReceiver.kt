package com.example.mlimi365.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.mlimi365.utils.ReminderScheduler

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            ReminderScheduler.rescheduleAllReminders(context)
        }
    }
}
