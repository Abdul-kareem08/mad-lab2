package tz.ac.suza.composebasicslab

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun FourQuadrantLayout() {
    Column(modifier = Modifier.fillMaxSize()) {

        Row(modifier = Modifier.weight(1f)) {

            QuadrantItem(
                title = "Android",
                description = "Jetpack Compose basics",
                color = Color(0xFFE3F2FD),
                modifier = Modifier.weight(1f)
            )

            QuadrantItem(
                title = "Kotlin",
                description = "Programming language",
                color = Color(0xFFFFF3E0),
                modifier = Modifier.weight(1f)
            )
        }

        Row(modifier = Modifier.weight(1f)) {

            QuadrantItem(
                title = "UI Design",
                description = "Layouts & Components",
                color = Color(0xFFE8F5E9),
                modifier = Modifier.weight(1f)
            )

            QuadrantItem(
                title = "Database",
                description = "Store app data",
                color = Color(0xFFFCE4EC),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun QuadrantItem(
    title: String,
    description: String,
    color: Color,
    modifier: Modifier = Modifier   // ✅ FIX muhimu
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = description
        )
    }
}