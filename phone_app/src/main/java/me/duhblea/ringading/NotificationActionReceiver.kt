package me.duhblea.ringading

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import me.duhblea.ringading.AppNotificationManager.EXTRA_NOTIFICATION_ID
import me.duhblea.ringading.AppNotificationManager.NOTIFICATION_ID

/**
 * Receives notification actions from the posted notification.
 */
class NotificationActionReceiver : BroadcastReceiver() {

    companion object {
        const val ACTION_STOP = "me.duhblea.notifications.ACTION_DISMISS"
    }

    override fun onReceive(context: Context, intent: Intent) {
        val notificationId = intent.getIntExtra(EXTRA_NOTIFICATION_ID, -1)

        // Verify that this is notification the application created, and process the actions.
        if (notificationId == NOTIFICATION_ID) {
            when (intent.action) {
                ACTION_STOP -> {
                    AppNotificationManager.closeNotification(context)
                    LocalRingtoneManager.stopRingtone()
                }
            }
        }
    }
}