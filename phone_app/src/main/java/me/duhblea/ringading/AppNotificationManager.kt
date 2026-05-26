package me.duhblea.ringading

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat

/**
 * Manages the notification posted to the device.
 */
object AppNotificationManager {
    private const val CHANNEL_ID = "ringer_channel"
    internal const val EXTRA_NOTIFICATION_ID = "ringFromWatchExtraNotificationId"
    internal const val NOTIFICATION_ID = 42908709

    /**
     * Shows the notification that the phone is ringing.
     *
     * @param context The context of the application.
     */
    @Synchronized
    fun showNotification(context: Context) {
        // Get the notification manager.
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Don't create a new notification if it's already posted.
        val notAlreadyPosted =
            notificationManager.activeNotifications?.find { notification ->
                notification.id == NOTIFICATION_ID
            } != null
        if (notAlreadyPosted) {
            return
        }

        // Create a notification channel
        val channel = NotificationChannel(
            CHANNEL_ID,
            context.getString(R.string.ring_from_watch_channel_label),
            NotificationManager.IMPORTANCE_HIGH
        )
        notificationManager.createNotificationChannel(channel)

        // Create a notification action's intent
        val stopIntent = Intent(
            context,
            NotificationActionReceiver::class.java
        ).apply {
            // Used as a confirmation in the broadcast receiver.
            action = NotificationActionReceiver.ACTION_STOP
            putExtra(EXTRA_NOTIFICATION_ID, NOTIFICATION_ID)
        }

        // Create the pending intent that actually gets attached to the notification
        val stopPendingIntent = PendingIntent.getBroadcast(
            context,
            1,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Build the notification and post it.
        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm) // Replace with your actual drawable resource
            .setContentTitle(context.getString(R.string.notification_title))
            .setContentText(context.getString(R.string.notification_content))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            // Add your custom buttons here
            .addAction(
                android.R.drawable.ic_menu_close_clear_cancel,
                context.getString(R.string.stop_label),
                stopPendingIntent
            )

        notificationManager.notify(NOTIFICATION_ID, builder.build())
    }

    @Synchronized
    fun closeNotification(context: Context) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(NOTIFICATION_ID)
    }
}