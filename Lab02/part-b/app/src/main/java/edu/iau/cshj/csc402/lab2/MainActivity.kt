package edu.iau.cshj.csc402.lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab2.ui.theme.Lab2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab2Theme(darkTheme = false) {
                Lab2App()
            }
        }
    }
}

private val tasks = listOf(
    6 to "Task 6 - Welcome screen",
    7 to "Task 7 - Student ID card",
    8 to "Task 8 - Attendance counter",
    9 to "Task 9 - Greeting card",
    10 to "Task 10 - Course list",
    11 to "Task 11 - Task tracker"
)

@Composable
fun Lab2App() {
    var selected by rememberSaveable { mutableIntStateOf(0) }

    BackHandler(enabled = selected != 0) { selected = 0 }

    when (selected) {
        6 -> WelcomeScreen()
        7 -> StudentIdScreen()
        8 -> AttendanceCounter()
        9 -> GreetingCard()
        10 -> CourseListScreen()
        11 -> TaskTrackerScreen()
        else -> TaskPicker(onPick = { selected = it })
    }
}

@Composable
fun TaskPicker(onPick: (Int) -> Unit, modifier: Modifier = Modifier) {
    Surface(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .safeDrawingPadding()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("CSC 402 Lab 2 - Part B", style = MaterialTheme.typography.headlineSmall)
            tasks.forEach { (number, label) ->
                Button(onClick = { onPick(number) }, modifier = Modifier.fillMaxWidth()) {
                    Text(label)
                }
            }
        }
    }
}
