package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.Navy
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground
import edu.iau.cshj.csc402.lab2.ui.theme.Lab2Theme

data class TeamTask(
    val id: Int,
    val title: String,
    val owner: String,
    val isDone: Boolean = false
)

private const val MY_OWN_NAME = "Rimas"

private val T11CardWhite = Color(0xFFFFFFFF)
private val T11TextGrey = Color(0xFF6B7A8F)
private val T11Subtitle = Color(0xFFB8C4D6)
private val T11GreyBg = Color(0xFFE6ECF4)
private val T11Divider = Color(0xFFDDE3EC)

@Composable
fun TaskTrackerScreen(modifier: Modifier = Modifier) {
    val tasks = remember {
        mutableStateListOf(
            TeamTask(1, "Create GitHub repository", "Fatimah", isDone = true),
            TeamTask(2, "Write project proposal", "Omar", isDone = true),
            TeamTask(3, "Design the login screen", "Noura"),
            TeamTask(4, "Set up Android Studio", "Yousef")
        )
    }

    val doneCount = tasks.count { it.isDone }
    val openCount = tasks.count { !it.isDone }

    Column(
        modifier
            .fillMaxSize()
            .background(ScreenBackground)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .background(Navy)
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text("Team Task Tracker", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Task 11 - Challenge", color = T11Subtitle, fontSize = 12.sp)
        }
        Box(
            Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(AndroidGreen)
        )

        Column(
            Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Navy)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    T11SummaryItem(doneCount, "Done", AndroidGreen)
                    T11SummaryItem(openCount, "Open", Color.White)
                    T11SummaryItem(tasks.size, "Total", Color.White)
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f, fill = false),
                contentPadding = PaddingValues(vertical = 2.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(tasks, key = { it.id }) { task ->
                    TaskRow(
                        task = task,
                        onToggle = {
                            val index = tasks.indexOfFirst { it.id == task.id }
                            if (index >= 0) tasks[index] = tasks[index].copy(isDone = !task.isDone)
                        }
                    )
                }
            }

            Button(
                onClick = {
                    val nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
                    tasks.add(TeamTask(id = nextId, title = "New task", owner = MY_OWN_NAME))
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AndroidGreen,
                    contentColor = Navy
                )
            ) { Text("+  Add task", fontWeight = FontWeight.Bold) }
        }
    }
}

@Composable
fun TaskRow(task: TeamTask, onToggle: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = T11CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.isDone,
                onCheckedChange = { onToggle() },
                colors = CheckboxDefaults.colors(
                    checkedColor = AndroidGreen,
                    checkmarkColor = Navy,
                    uncheckedColor = T11Divider
                )
            )
            Column(Modifier.weight(1f)) {
                Text(
                    task.title,
                    color = if (task.isDone) T11TextGrey else Navy,
                    fontSize = 15.sp,
                    fontWeight = if (task.isDone) FontWeight.Normal else FontWeight.Bold,
                    textDecoration = if (task.isDone) TextDecoration.LineThrough else TextDecoration.None
                )
                Text(task.owner, color = T11TextGrey, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun T11SummaryItem(value: Int, label: String, valueColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("$value", color = valueColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(label, color = T11GreyBg, fontSize = 12.sp)
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskTrackerScreenPreview() {
    Lab2Theme(darkTheme = false) { TaskTrackerScreen() }
}
