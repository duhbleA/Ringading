package me.duhblea.ringading

import android.content.Context
import android.media.AudioAttributes
import android.media.Ringtone
import android.media.RingtoneManager

object RingManager {
    private var ringtone: Ringtone? = null

    @Synchronized
    fun playRingtone(context: Context) {
        if (ringtone != null) {
            return
        }

        ringtone = RingtoneManager.getRingtone(
            context,
            RingtoneManager.getDefaultUri(RingtoneManager.TYPE_RINGTONE)
        ).apply {
            audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ALARM)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
            play()
        }
    }

    @Synchronized
    fun stopRingtone() {
        ringtone?.stop()
        ringtone = null
    }
}