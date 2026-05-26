package me.duhblea.ringading

import android.util.Log
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.WearableListenerService
import me.duhblea.common.MessagingConstants
import java.nio.ByteBuffer

/**
 * Receives messages from a paired wearable.
 */
class PhoneRingerService : WearableListenerService() {

    override fun onMessageReceived(messageEvent: MessageEvent) {
        super.onMessageReceived(messageEvent)

        when (messageEvent.path) {
            MessagingConstants.RING_MESSAGE_ID -> {
                val shouldRing = String(messageEvent.data).toBoolean()
                if (shouldRing) {
                    AppNotificationManager.showNotification(this@PhoneRingerService)
                    LocalRingtoneManager.playRingtone(this@PhoneRingerService)
                } else {
                    AppNotificationManager.closeNotification(this@PhoneRingerService)
                    LocalRingtoneManager.stopRingtone()
                }

            }

            else -> {
                Log.e(
                    this::class.java.simpleName,
                    "Received unknown message event: ${messageEvent.path}"
                )
            }
        }
    }
}