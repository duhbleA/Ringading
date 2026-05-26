package me.duhblea.ringading

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import me.duhblea.ringading.AppNotificationManager.EXTRA_NOTIFICATION_ID
import me.duhblea.ringading.AppNotificationManager.NOTIFICATION_ID

class NotificationActionReceiver : BroadcastReceiver() {

    companion object {
        const val ACTION_STOP = "me.duhblea.notifications.ACTION_DISMISS"
    }

    override fun onReceive(context: Context, intent: Intent) {
        val notificationId = intent.getIntExtra(EXTRA_NOTIFICATION_ID, -1)

        if (notificationId == NOTIFICATION_ID) {
            when (intent.action) {
                ACTION_STOP -> {
                    AppNotificationManager.closeNotification(context)
                    RingManager.stopRingtone()
                }
            }
        }
    }
}