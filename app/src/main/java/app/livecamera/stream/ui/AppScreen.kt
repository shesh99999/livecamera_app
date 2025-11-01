package app.livecamera.stream.ui

import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.FlashlightOn
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SwitchCamera
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension

@Composable
fun AppScreen() {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        val (exitButton, openGlView, buttonGrid, sliderLayout, topButtons, infoOverlay, whiteOverlay, webView) = createRefs()

        val guideline = createGuidelineFromStart(0.75f)

        Box(
            modifier = Modifier
                .constrainAs(whiteOverlay) {
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .fillMaxSize()
                .background(Color.White)
        )

        AndroidView(factory = {
            WebView(it).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            }
        }, modifier = Modifier.constrainAs(webView) {
            top.linkTo(parent.top)
            bottom.linkTo(parent.bottom)
            start.linkTo(parent.start)
            end.linkTo(parent.end)
        })

        ExtendedFloatingActionButton(
            onClick = { /*TODO*/ },
            modifier = Modifier
                .constrainAs(exitButton) {
                    bottom.linkTo(parent.bottom, margin = 30.dp)
                    start.linkTo(parent.start, margin = 20.dp)
                }
                .width(80.dp)
                .height(40.dp),
            containerColor = Color(0x80000000) // HALF_CLEAR_BLACK
        ) {
            Text("Exit", color = Color.Red)
        }

        // This is a placeholder for the custom OpenGlView
        AndroidView(factory = {
            // com.pedro.library.view.OpenGlView(it)
            View(it)
        }, modifier = Modifier.constrainAs(openGlView) {
            top.linkTo(parent.top)
            start.linkTo(parent.start, margin = 100.dp)
            end.linkTo(guideline)
            width = Dimension.fillToConstraints
            height = Dimension.matchParent
        })


        ConstraintLayout(
            modifier = Modifier
                .constrainAs(buttonGrid) {
                    top.linkTo(parent.top, margin = 80.dp)
                    bottom.linkTo(parent.bottom, margin = 80.dp)
                    start.linkTo(guideline)
                    end.linkTo(parent.end)
                }
                .fillMaxHeight()
        ) {
            val (videoSource, flashlight, pictureButton, startStop, settingsButton, switchCamera) = createRefs()

            FloatingActionButton(
                onClick = { /*TODO*/ },
                modifier = Modifier.constrainAs(videoSource) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                },
                containerColor = Color.White,
            ) {
                Icon(Icons.Default.MoreVert, contentDescription = null, tint = Color.Black)
            }

            FloatingActionButton(
                onClick = { /*TODO*/ },
                modifier = Modifier.constrainAs(flashlight) {
                    top.linkTo(parent.top)
                    start.linkTo(videoSource.end)
                },
                containerColor = Color.White,
            ) {
                Icon(Icons.Default.FlashlightOn, contentDescription = null, tint = Color.Black)
            }
            FloatingActionButton(
                onClick = { /*TODO*/ },
                modifier = Modifier.constrainAs(pictureButton) {
                    top.linkTo(videoSource.bottom)
                    start.linkTo(parent.start)
                },
                containerColor = Color.White,
            ) {
                Icon(Icons.Default.CameraAlt, contentDescription = null, tint = Color.Black)
            }
            FloatingActionButton(
                onClick = { /*TODO*/ },
                modifier = Modifier.constrainAs(startStop) {
                    top.linkTo(flashlight.bottom)
                    start.linkTo(pictureButton.end)
                },
                containerColor = Color.White,
            ) {
                Icon(Icons.Default.RadioButtonChecked, contentDescription = null, tint = Color.Red)
            }
            FloatingActionButton(
                onClick = { /*TODO*/ },
                modifier = Modifier.constrainAs(settingsButton) {
                    top.linkTo(pictureButton.bottom)
                    start.linkTo(parent.start)
                },
                containerColor = Color.White,
            ) {
                Icon(Icons.Default.Settings, contentDescription = null, tint = Color.Black)
            }
            FloatingActionButton(
                onClick = { /*TODO*/ },
                modifier = Modifier.constrainAs(switchCamera) {
                    top.linkTo(startStop.bottom)
                    start.linkTo(settingsButton.end)
                },
                containerColor = Color.White,
            ) {
                Icon(Icons.Default.SwitchCamera, contentDescription = null, tint = Color.Black)
            }
        }

        Column(
            modifier = Modifier.constrainAs(sliderLayout) {
                top.linkTo(parent.top, margin = 80.dp)
                bottom.linkTo(parent.bottom, margin = 80.dp)
                start.linkTo(guideline)
                end.linkTo(guideline)
            },
            verticalArrangement = Arrangement.Center
        ) {
            Slider(value = 0.5f, onValueChange = {}, modifier = Modifier.height(200.dp))
            Slider(value = 0.5f, onValueChange = {}, modifier = Modifier.height(200.dp))
        }

        Row(
            modifier = Modifier
                .constrainAs(topButtons) {
                    top.linkTo(parent.top, margin = 5.dp)
                    start.linkTo(parent.start, margin = 15.dp)
                    end.linkTo(parent.end, margin = 5.dp)
                }
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            ExtendedFloatingActionButton(onClick = { /*TODO*/ }) { Text("Club ▼") }
            ExtendedFloatingActionButton(onClick = { /*TODO*/ }) { Text("Match ▼") }
            ExtendedFloatingActionButton(onClick = { /*TODO*/ }) { Text("Web ▼") }
            ExtendedFloatingActionButton(onClick = { /*TODO*/ }) { Text("Youtube ▼") }
            ExtendedFloatingActionButton(onClick = { /*TODO*/ }) { Text("1080 ▼") }
            ExtendedFloatingActionButton(onClick = { /*TODO*/ }, containerColor = Color.Red) { Text("START STREAMING") }
        }

        // Info Overlay
        val showInfoOverlay = remember { mutableStateOf(false) }
        if (showInfoOverlay.value) {
            Box(
                modifier = Modifier
                    .constrainAs(infoOverlay) {
                        top.linkTo(parent.top, margin = 100.dp)
                        start.linkTo(parent.start, margin = 25.dp)
                    }
                    .size(width = 150.dp, height = 90.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0x80FFFFFF)) // Assuming bg_rounded_corners is a semi-transparent white
            ) {
                Row(Modifier.padding(5.dp)) {
                    Column {
                        Text("Location Fix:", fontSize = 11.sp, color = Color.Cyan)
                        Text("Stream Path:", fontSize = 11.sp, color = Color.Magenta)
                        Text("Bitrate:", fontSize = 11.sp, color = Color.Magenta)
                        Text("Recording:", fontSize = 11.sp, color = Color.Magenta)
                        Text("TAK Server:", fontSize = 11.sp, color = Color.Magenta)
                    }
                    Column(Modifier.padding(start = 5.dp)) {
                        Text("✓", fontSize = 11.sp, color = Color.Green, textAlign = TextAlign.End)
                        Text("Path Name", fontSize = 11.sp, color = Color.Cyan, textAlign = TextAlign.End)
                        Text("Value", fontSize = 11.sp, color = Color.Cyan, textAlign = TextAlign.End)
                        Text("●", fontSize = 11.sp, color = Color.Red, textAlign = TextAlign.End)
                        Text("Offline", fontSize = 11.sp, color = Color.Yellow, textAlign = TextAlign.End)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 851, heightDp = 480) // Typical landscape dimensions
@Composable
fun AppScreenPreview() {
    AppScreen()
}