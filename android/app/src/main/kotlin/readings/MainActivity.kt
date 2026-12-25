package readings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlin.math.sqrt
import lesson07.RunningStats

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                Surface(Modifier.fillMaxSize()) { ReadingsScreen() }
            }
        }
    }
}

@Composable
fun ReadingsScreen() {
    var text by rememberSaveable { mutableStateOf("") }
    var mistake by rememberSaveable { mutableStateOf<String?>(null) }
    var values by rememberSaveable { mutableStateOf(listOf<Double>()) }

    val stats = RunningStats()
    for (value in values) stats.add(value)

    Column(
        Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Readings", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = text,
            onValueChange = { text = it; mistake = null },
            label = { Text("Measurement") },
            isError = mistake != null,
            supportingText = { Text(mistake ?: "") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = {
                when (val entry = readEntry(text)) {
                    is Entry.Reading -> { values = values + entry.value; text = "" }
                    is Entry.Mistake -> mistake = entry.message
                }
            }) { Text("Add") }
            TextButton(onClick = { values = emptyList() }, enabled = values.isNotEmpty()) { Text("Clear all") }
        }
        Text("Count: ${stats.count}")
        Text("Mean: ${(if (stats.count == 0) null else stats.mean).shown()}")
        Text("Standard deviation: ${stats.variance?.let { sqrt(it) }.shown()}")
        if (values.isNotEmpty()) Text("Values: ${values.joinToString()}")
    }
}
