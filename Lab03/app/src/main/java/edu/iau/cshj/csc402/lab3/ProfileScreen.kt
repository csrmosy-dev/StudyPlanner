package edu.iau.cshj.csc402.lab3

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.iau.cshj.csc402.lab3.ui.theme.Lab3Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    applyInnerPadding: Boolean = true
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(title = { Text("My Profile") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(
                    painter = painterResource(R.drawable.ic_edit),
                    contentDescription = "Edit profile"
                )
            }
        }
    ) { innerPadding ->
        val contentModifier = if (applyInnerPadding) Modifier.padding(innerPadding) else Modifier
        StudentCard(
            student = sampleStudent,
            modifier = contentModifier.padding(16.dp)
        )
    }
}

@Preview(name = "innerPadding ignored", showSystemUi = true)
@Composable
private fun ProfileScreenWrongPreview() {
    Lab3Theme {
        ProfileScreen(applyInnerPadding = false)
    }
}

@Preview(name = "innerPadding applied", showSystemUi = true)
@Preview(name = "innerPadding applied dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ProfileScreenPreview() {
    Lab3Theme {
        ProfileScreen()
    }
}
