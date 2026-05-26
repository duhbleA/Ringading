package me.duhblea.ringading

import android.util.Log
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.WearableListenerService
import me.duhblea.common.MessagingConstants

class PhoneRingerService : WearableListenerService() {

    override fun onMessageReceived(messageEvent: MessageEvent) {
        super.onMessageReceived(messageEvent)

        when (messageEvent.path) {
            MessagingConstants.RING_MESSAGE_ID -> {
                AppNotificationManager.showNotification(this@PhoneRingerService)
                RingManager.playRingtone(this@PhoneRingerService)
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