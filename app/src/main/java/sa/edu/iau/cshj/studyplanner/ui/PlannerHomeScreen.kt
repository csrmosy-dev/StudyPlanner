package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "",
    val totalTasks: Int = 0,
    val doneTasks: Int = 0,
    val tasks: List<String> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkDoneClick: () -> Unit,
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .safeDrawingPadding()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(uiState.greeting, style = MaterialTheme.typography.headlineMedium)
            Text("${uiState.doneTasks} of ${uiState.totalTasks} done")
            Button(
                onClick = onMarkDoneClick,
                enabled = uiState.doneTasks < uiState.totalTasks
            ) {
                Text("Mark one task done")
            }
            Text("My study tasks", style = MaterialTheme.typography.titleMedium)
            uiState.tasks.forEach { task ->
                OutlinedButton(
                    onClick = { onTaskClick(task) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(task)
                }
            }
        }
    }
}

@Composable
fun PlannerHomeRoute(onTaskClick: (String) -> Unit) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                greeting = "Hello, Rimas",
                totalTasks = 3,
                doneTasks = 0,
                tasks = listOf("Lab 5 report", "Revise CSC 402 Lecture 4", "Practice Kotlin lambdas")
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkDoneClick = {
            uiState = uiState.copy(doneTasks = uiState.doneTasks + 1)
        },
        onTaskClick = onTaskClick
    )
}

@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerHomeNothingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                greeting = "Hello, Rimas",
                totalTasks = 3,
                doneTasks = 0,
                tasks = listOf("Lab 5 report", "Revise CSC 402 Lecture 4", "Practice Kotlin lambdas")
            ),
            onMarkDoneClick = {},
            onTaskClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerHomeAllDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                greeting = "Hello, Rimas",
                totalTasks = 3,
                doneTasks = 3,
                tasks = listOf("Lab 5 report", "Revise CSC 402 Lecture 4", "Practice Kotlin lambdas")
            ),
            onMarkDoneClick = {},
            onTaskClick = {}
        )
    }
}
