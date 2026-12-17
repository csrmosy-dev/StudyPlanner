package edu.iau.cshj.csc402.lab3

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private val PuzzleGreen = Color(0xFF3DDC84)
private val PuzzleOutline = Color(0xFFB0B8C4)

@Composable
fun ChainA(modifier: Modifier = Modifier) {
    Text(
        text = "content",
        modifier = modifier
            .border(1.dp, PuzzleOutline)
            .background(PuzzleGreen)
            .padding(24.dp)
    )
}

@Composable
fun ChainB(modifier: Modifier = Modifier) {
    Text(
        text = "content",
        modifier = modifier
            .border(1.dp, PuzzleOutline)
            .padding(24.dp)
            .background(PuzzleGreen)
    )
}

@Composable
fun ChainC(modifier: Modifier = Modifier) {
    Text(
        text = "content",
        modifier = modifier
            .border(1.dp, PuzzleOutline)
            .clip(RoundedCornerShape(16.dp))
            .background(PuzzleGreen)
            .padding(24.dp)
    )
}

@Preview(showBackground = true, name = "Modifier order puzzle")
@Composable
private fun ModifierOrderPreview() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Chain A: background then padding")
        ChainA()
        Text("Chain B: padding then background")
        ChainB()
        Text("Chain C: clip then background")
        ChainC()
    }
}
