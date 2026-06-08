package me.duhblea.ringading.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.wear.compose.foundation.lazy.TransformingLazyColumn
import androidx.wear.compose.foundation.lazy.rememberTransformingLazyColumnState
import androidx.wear.compose.material3.AppScaffold
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.ScreenScaffold
import androidx.wear.compose.material3.SurfaceTransformation
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.lazy.rememberTransformationSpec
import androidx.wear.compose.material3.lazy.transformedHeight
import androidx.wear.compose.ui.tooling.preview.WearPreviewDevices
import androidx.wear.compose.ui.tooling.preview.WearPreviewFontScales
import me.duhblea.ringading.R
import me.duhblea.ringading.presentation.theme.RingadingTheme

/**
 * The launcher activity for Ringading's WearOS app.
 */
class MainWearOSActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel = remember { ViewModel(this) }
            ActivityDisplay(viewModel)
        }

    }
}

@Composable
private fun ActivityDisplay(viewModel: ViewModel) {
    RingadingTheme {
        AppScaffold {
            val listState = rememberTransformingLazyColumnState()
            val transformationSpec = rememberTransformationSpec()
            ScreenScaffold(
                scrollState = listState,
            ) { contentPadding ->
                TransformingLazyColumn(contentPadding = contentPadding, state = listState) {
                    item {
                        ListHeader(
                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .transformedHeight(this, transformationSpec),
                            transformation = SurfaceTransformation(transformationSpec),
                        ) {
                            Text(text = stringResource(R.string.ring_phone_label))
                        }
                    }
                    item {
                        Button(
                            onClick = { viewModel.sendRingMessage() },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = true
                        ) {
                            Text(
                                text = stringResource(R.string.ring_label),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                    item {
                        Button(
                            onClick = { viewModel.sendStopRingingMessage() },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = true
                        ) {
                            Text(
                                text = stringResource(R.string.stop_label),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }
}


@WearPreviewDevices
@WearPreviewFontScales
@Composable
private fun DefaultPreview() {
    ActivityDisplay(ViewModel(LocalContext.current))
}