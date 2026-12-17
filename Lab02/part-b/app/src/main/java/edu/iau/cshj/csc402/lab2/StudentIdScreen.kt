package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.Navy
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground
import edu.iau.cshj.csc402.lab2.ui.theme.Lab2Theme

private const val MY_NAME = "Rimas Alotaibi"
private const val MY_INITIALS = "RA"
private const val MY_MAJOR = "Computer Science"
private const val MY_ID = "2240007748"
private const val MY_LEVEL = "Level 4"
private const val MY_GPA = "4.42"
private const val MY_CREDITS = "78"

private val T7CardWhite = Color(0xFFFFFFFF)
private val T7TextGrey = Color(0xFF6B7A8F)
private val T7Subtitle = Color(0xFFB8C4D6)
private val T7ChipGreenBg = Color(0xFFDDF6E8)
private val T7ChipGreenFg = Color(0xFF1E9E5A)
private val T7ChipGreyBg = Color(0xFFE6ECF4)
private val T7Divider = Color(0xFFDDE3EC)

@Composable
fun StudentIdScreen(modifier: Modifier = Modifier) {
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
            Text("Student ID", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Task 7 - Row & Column", color = T7Subtitle, fontSize = 12.sp)
        }
        Box(
            Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(AndroidGreen)
        )

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = T7CardWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Navy),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(MY_INITIALS, color = AndroidGreen, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    }

                    Spacer(Modifier.width(16.dp))

                    Column {
                        Text(MY_NAME, color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(MY_MAJOR, color = T7TextGrey, fontSize = 14.sp)
                        Text(
                            MY_ID,
                            color = T7TextGrey,
                            fontSize = 14.sp,
                            fontFamily = FontFamily.Monospace
                        )

                        Spacer(Modifier.height(8.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            T7Chip(MY_LEVEL, T7ChipGreenBg, T7ChipGreenFg)
                            T7Chip("CSHJ", T7ChipGreyBg, Navy)
                        }
                    }
                }
            }

            HorizontalDivider(color = T7Divider)

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = T7CardWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    StatItem(value = MY_GPA, label = "GPA")
                    StatItem(value = MY_CREDITS, label = "Credits")
                    StatItem(value = "Active", label = "Status")
                }
            }
        }
    }
}

@Composable
fun StatItem(value: String, label: String, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(label, color = T7TextGrey, fontSize = 12.sp)
    }
}

@Composable
private fun T7Chip(text: String, background: Color, contentColor: Color) {
    Box(
        Modifier
            .clip(RoundedCornerShape(50))
            .background(background)
            .padding(horizontal = 12.dp, vertical = 5.dp)
    ) {
        Text(text, color = contentColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
private fun StudentIdScreenPreview() {
    Lab2Theme(darkTheme = false) { StudentIdScreen() }
}
