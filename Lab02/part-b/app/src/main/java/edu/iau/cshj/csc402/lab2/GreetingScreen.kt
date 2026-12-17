package edu.iau.cshj.csc402.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.iau.cshj.csc402.lab2.ui.theme.Navy
import edu.iau.cshj.csc402.lab2.ui.theme.AndroidGreen
import edu.iau.cshj.csc402.lab2.ui.theme.ScreenBackground
import edu.iau.cshj.csc402.lab2.ui.theme.Lab2Theme

private val T9CardWhite = Color(0xFFFFFFFF)
private val T9TextGrey = Color(0xFF6B7A8F)
private val T9Subtitle = Color(0xFFB8C4D6)
private val T9ChipBg = Color(0xFFDDF6E8)
private val T9ChipFg = Color(0xFF1E9E5A)
private val T9Divider = Color(0xFFDDE3EC)
private val T9GreyBg = Color(0xFFE6ECF4)

@Composable
fun GreetingCard(modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }
    var submittedName by remember { mutableStateOf("") }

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
            Text("Greeting Card", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Task 9 - TextField & state", color = T9Subtitle, fontSize = 12.sp)
        }
        Box(
            Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(AndroidGreen)
        )

        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Your name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = T9CardWhite,
                    unfocusedContainerColor = T9CardWhite,
                    focusedTextColor = Navy,
                    unfocusedTextColor = Navy,
                    focusedBorderColor = AndroidGreen,
                    unfocusedBorderColor = T9Divider,
                    focusedLabelColor = T9ChipFg,
                    unfocusedLabelColor = T9TextGrey,
                    cursorColor = Navy
                )
            )

            Button(
                onClick = { submittedName = name.trim() },
                enabled = name.isNotBlank(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AndroidGreen,
                    contentColor = Navy,
                    disabledContainerColor = T9GreyBg,
                    disabledContentColor = Navy.copy(alpha = 0.35f)
                )
            ) { Text("Show greeting", fontWeight = FontWeight.Bold) }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = T9CardWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (submittedName.isEmpty()) {
                        Text(
                            "Type your name above\nto see the greeting.",
                            color = T9TextGrey,
                            fontSize = 15.sp,
                            textAlign = TextAlign.Center
                        )
                    } else {
                        Text(
                            "Marhaba, $submittedName!",
                            color = Navy,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Your name has ${submittedName.count { it.isLetter() }} letters.",
                            color = T9TextGrey,
                            fontSize = 14.sp
                        )
                        Box(
                            Modifier
                                .clip(RoundedCornerShape(50))
                                .background(T9ChipBg)
                                .padding(horizontal = 12.dp, vertical = 5.dp)
                        ) {
                            Text(
                                "CSC 402 - Lab 2",
                                color = T9ChipFg,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GreetingCardPreview() {
    Lab2Theme(darkTheme = false) { GreetingCard() }
}
