package me.duhblea.ringading

import android.content.Context
import android.media.AudioAttributes
import android.media.Ringtone
import android.media.RingtoneManager
import me.duhblea.ringading.LocalRingtoneManager.stopRingtone

/**
 * Activates and deactivates the phone's ringtone.
 */
object LocalRingtoneManager {
    private var ringtone: Ringtone? = null

    /**
     * Plays the phone's ringtone until [stopRingtone] is called.
     *
     * @param context The context of the application.
     */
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

    /**
     * Stops the phone's ringtone from playing.
     *
     * @param context The context of the application.
     */
    @Synchronized
    fun stopRingtone() {
        ringtone?.stop()
        ringtone = null
    }
}