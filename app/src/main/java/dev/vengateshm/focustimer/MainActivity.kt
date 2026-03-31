package dev.vengateshm.focustimer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dev.vengateshm.focustimer.ui.TimerScreen
import dev.vengateshm.focustimer.ui.theme.FocusTimerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FocusTimerTheme {
                TimerScreen()
            }
        }
    }
}
