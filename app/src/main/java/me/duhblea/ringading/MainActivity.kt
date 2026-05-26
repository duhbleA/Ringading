package me.duhblea.ringading

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import me.duhblea.ringading.ui.theme.RingadingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RingadingTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UserExperience(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun UserExperience(modifier: Modifier = Modifier) {
    val activity = LocalActivity.current
    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = stringResource(R.string.explanation),
            modifier = modifier
        )
        Button(onClick = {
            activity?.let {
                AppNotificationManager.closeNotification(it)
                RingManager.stopRingtone()
            }
        }) {
            Text(
                text = "Stop Ringer",
                modifier = modifier
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserExperiencePreview() {
    RingadingTheme {
        UserExperience()
    }
}