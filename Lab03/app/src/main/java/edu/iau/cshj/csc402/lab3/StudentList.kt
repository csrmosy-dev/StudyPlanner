package edu.iau.cshj.csc402.lab3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab3.ui.theme.Lab3Theme

val classmates = listOf(
    sampleStudent,
    Student("Abdulrahman Al-Mutairi", "Computer Science, Level 7", "4.10", "abdulrahman@iau.edu.sa", "Dammam"),
    Student("Noura Al-Harbi", "Computer Science, Level 6", "4.85", "noura@iau.edu.sa", "Khobar"),
    Student("Ahmed Al-Qahtani", "Computer Science, Level 7", "3.95", "ahmed@iau.edu.sa", "Jubail")
)

@Composable
fun StudentList(
    students: List<Student>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(students) { student ->
            StudentCard(student)
        }
    }
}

@Preview(showBackground = true, name = "Reusable card in a list")
@Composable
private fun StudentListPreview() {
    Lab3Theme {
        Surface {
            StudentList(classmates)
        }
    }
}
