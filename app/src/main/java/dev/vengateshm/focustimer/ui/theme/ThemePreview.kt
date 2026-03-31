package dev.vengateshm.focustimer.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ThemeColorSample() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "FocusTimer Tomato Theme", style = MaterialTheme.typography.headlineMedium)
        
        Button(onClick = { }) {
            Text("Primary Button")
        }
        
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                "Primary Container",
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Surface(
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Secondary", modifier = Modifier.padding(8.dp), color = MaterialTheme.colorScheme.onSecondary)
            }
            Surface(
                color = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Tertiary", modifier = Modifier.padding(8.dp), color = MaterialTheme.colorScheme.onTertiary)
            }
        }
    }
}

@Preview(showBackground = true, name = "Light Theme")
@Composable
fun LightThemePreview() {
    FocusTimerTheme(darkTheme = false, dynamicColor = false) {
        Scaffold { padding ->
            Surface(modifier = Modifier.padding(padding)) {
                ThemeColorSample()
            }
        }
    }
}

@Preview(showBackground = true, name = "Dark Theme")
@Composable
fun DarkThemePreview() {
    FocusTimerTheme(darkTheme = true, dynamicColor = false) {
        Scaffold { padding ->
            Surface(modifier = Modifier.padding(padding)) {
                ThemeColorSample()
            }
        }
    }
}
