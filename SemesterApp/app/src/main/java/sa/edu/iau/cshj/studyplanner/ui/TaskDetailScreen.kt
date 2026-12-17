package sa.edu.iau.cshj.studyplanner.ui

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.model.findTask
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class TaskDetailUiState(
    val title: String = "",
    val course: String = ""
)

@Composable
fun TaskDetailScreen(
    uiState: TaskDetailUiState,
    onShareClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .safeDrawingPadding()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(uiState.course, style = MaterialTheme.typography.labelLarge)
            Text(uiState.title, style = MaterialTheme.typography.headlineMedium)
            Button(onClick = onShareClick) { Text("Share") }
            OutlinedButton(onClick = onBackClick) { Text("Back") }
        }
    }
}

@Composable
fun TaskDetailRoute(id: Int, onBackClick: () -> Unit) {
    val context = LocalContext.current
    val task = findTask(id)
    val title = task?.title ?: "Unknown task"

    TaskDetailScreen(
        uiState = TaskDetailUiState(title = title, course = task?.course ?: ""),
        onShareClick = {
            val send = Intent(Intent.ACTION_SEND).apply {
                putExtra(Intent.EXTRA_TEXT, "Today I'm studying: $title")
                type = "text/plain"
            }
            context.startActivity(Intent.createChooser(send, "Share via"))
        },
        onBackClick = onBackClick
    )
}

@Preview(showBackground = true, name = "Lab task")
@Composable
private fun TaskDetailLabPreview() {
    StudyPlannerTheme {
        TaskDetailScreen(
            uiState = TaskDetailUiState("Lab 7 task list", "CSC 402"),
            onShareClick = {},
            onBackClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Revision task")
@Composable
private fun TaskDetailRevisionPreview() {
    StudyPlannerTheme {
        TaskDetailScreen(
            uiState = TaskDetailUiState("Revise Lecture 7 slides", "CSC 402"),
            onShareClick = {},
            onBackClick = {}
        )
    }
}
