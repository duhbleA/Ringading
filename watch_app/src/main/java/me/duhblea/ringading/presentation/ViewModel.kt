package me.duhblea.ringading.presentation

import android.app.Activity
import android.util.Log
import android.widget.Toast
import com.google.android.gms.wearable.Wearable
import com.google.android.gms.wearable.Wearable.getMessageClient
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import me.duhblea.common.MessagingConstants.RING_MESSAGE_ID
import me.duhblea.ringading.R

/**
 * View model containing action processing driven from the user experience.
 *
 * @param activity The activity displaying the content this view model controls/provides control
 * for.
 */
internal class ViewModel(private val activity: Activity?) {
    /**
     * Instance of the node client which enumerates devices the wearable is connected to.
     */
    private val nodeClient by lazy { activity?.let { Wearable.getNodeClient(activity) } }

    /**
     * Instance of the messaging client, which can send messages back and forth from a companion
     * app to the wearable, and vice versa.
     */
    private val messageClient by lazy { activity?.let { getMessageClient(activity) } }

    private val scope = CoroutineScope(Dispatchers.IO + CoroutineExceptionHandler { _, throwable ->
        Log.e(
            this::class.java.simpleName,
            "Exception when sending message to ring device: ${throwable.message}"
        )
    })


    /**
     * Attempts to send a message to the companion app on a paired phone to ring it.
     */
    internal fun sendRingMessage() {
        sendMessage(true)
    }

    /**
     * Attempts to send a message to the companion app on a paired phone to stop ringing it.
     */
    internal fun sendStopRingingMessage() {
        sendMessage(false)
    }

    private fun sendMessage(shouldRing: Boolean) {
        scope.launch {
            // Find all connected devices (nodes)
            nodeClient?.connectedNodes?.addOnCompleteListener { nonNullActivity ->
                val result = nonNullActivity.result
                // If no devices are connected, alert the user.
                if (activity != null && result.isEmpty()) {
                    Toast.makeText(
                        activity,
                        activity.getString(R.string.no_devices_label),
                        Toast.LENGTH_LONG
                    ).show()
                }

                // If devices are found, iterate over, send a message to the paired device to
                // ring itself, and show the toast to the user.
                nonNullActivity.result.forEach { node ->
                    messageClient?.sendMessage(
                        node.id, RING_MESSAGE_ID,
                        shouldRing.toString().toByteArray()
                    )
                    activity?.let {
                        Toast.makeText(
                            it,
                            it.getString(
                                if (shouldRing) R.string.ringing_label else R.string.stop_ringing_on_label,
                                node.displayName
                            ),
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }
    }
}