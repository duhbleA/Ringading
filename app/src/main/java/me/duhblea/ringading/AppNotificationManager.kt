package me.duhblea.ringading

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat

object AppNotificationManager {
    private const val CHANNEL_ID = "ringer_channel"
    private const val CHANNEL_NAME = "Ring from Watch"

    internal const val EXTRA_NOTIFICATION_ID = "ringFromWatchExtraNotificationId"
    internal const val NOTIFICATION_ID = 42908709

    fun showNotification(context: Context) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val channel = NotificationChannel(
            CHANNEL_ID,
            CHANNEL_NAME,
            NotificationManager.IMPORTANCE_HIGH
        )
        notificationManager.createNotificationChannel(channel)

        val stopIntent = Intent(
            context,
            NotificationActionReceiver::class.java
        ).apply {
            action = NotificationActionReceiver.ACTION_STOP
            putExtra(EXTRA_NOTIFICATION_ID, NOTIFICATION_ID)
        }

        val stopPendingIntent = PendingIntent.getBroadcast(
            context,
            1,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm) // Replace with your actual drawable resource
            .setContentTitle("Find my phone")
            .setContentText("Your phone is ringing from your watch")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            // Add your custom buttons here
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Stop", stopPendingIntent)

        notificationManager.notify(NOTIFICATION_ID, builder.build())
    }

    fun closeNotification(context: Context) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(NOTIFICATION_ID)
    }
}