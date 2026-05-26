package me.duhblea.ringading.presentation

import android.app.Activity
import android.widget.Toast
import com.google.android.gms.wearable.Wearable
import com.google.android.gms.wearable.Wearable.getMessageClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import me.duhblea.common.MessagingConstants.RING_MESSAGE_ID

internal class ViewModel(private val activity: Activity?) {
    private val nodeClient by lazy { activity?.let { Wearable.getNodeClient(activity) } }
    private val messageClient by lazy { activity?.let { getMessageClient(activity) } }


    internal fun sendRingPhoneMessage() {
        // Use Coroutine to handle the asynchronous network call to the phone node
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // Find all connected devices (nodes)
                nodeClient?.connectedNodes?.addOnCompleteListener {
                    val result = it.result
                    if (activity != null && result.isEmpty()) {
                        Toast.makeText(
                            activity,
                            "No devices were connected to the watch",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                    it.result.forEach { node ->
                        messageClient?.sendMessage(
                            node.id, RING_MESSAGE_ID,
                            byteArrayOf()
                        )
                        Toast.makeText(
                            activity,
                            "Ringing ${node.displayName}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}