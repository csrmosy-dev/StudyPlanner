package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.Navy
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground
import edu.iau.cshj.csc402.lab2.ui.theme.Lab2Theme

private val T8CardWhite = Color(0xFFFFFFFF)
private val T8TextGrey = Color(0xFF6B7A8F)
private val T8Subtitle = Color(0xFFB8C4D6)
private val T8GreyBg = Color(0xFFE6ECF4)

@Composable
fun AttendanceCounter(modifier: Modifier = Modifier) {
    var count by remember { mutableStateOf(0) }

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
            Text("Attendance Counter", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Task 8 - remember & state", color = T8Subtitle, fontSize = 12.sp)
        }
        Box(
            Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(AndroidGreen)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "STUDENTS PRESENT",
                color = T8TextGrey,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Card(
                modifier = Modifier.fillMaxWidth(0.72f),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = T8CardWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 22.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("$count", color = Navy, fontSize = 52.sp, fontWeight = FontWeight.Bold)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(0.72f),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Button(
                    onClick = { if (count > 0) count-- },
                    enabled = count > 0,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = T8GreyBg,
                        contentColor = Navy,
                        disabledContainerColor = T8GreyBg.copy(alpha = 0.6f),
                        disabledContentColor = Navy.copy(alpha = 0.35f)
                    )
                ) { Text("−", fontSize = 20.sp, fontWeight = FontWeight.Bold) }

                Button(
                    onClick = { count++ },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AndroidGreen,
                        contentColor = Navy
                    )
                ) { Text("+", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
            }

            OutlinedButton(onClick = { count = 0 }, enabled = count > 0) {
                Text("Reset", color = T8TextGrey, fontWeight = FontWeight.Bold)
            }

            Text(
                text = if (count == 0) "Tap + to check a student in."
                       else "$count of 30 students checked in.",
                color = T8TextGrey,
                fontSize = 14.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AttendanceCounterPreview() {
    Lab2Theme(darkTheme = false) { AttendanceCounter() }
}
