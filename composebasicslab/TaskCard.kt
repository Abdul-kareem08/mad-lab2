package tz.ac.suza.composebasicslab


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TaskCard(
    title: String,
    description: String,
    priority: String
) {
    val borderColor = when (priority) {
        "High" -> Color.Red
        "Medium" -> Color(0xFFFFA500) // Orange
        "Low" -> Color.Green
        else -> Color.Gray
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.height(IntrinsicSize.Min) // 👈 border ijaze vizuri
        ) {

            // 🔴 Left colored border
            Box(
                modifier = Modifier
                    .width(8.dp)
                    .fillMaxHeight()
                    .background(borderColor)
            )

            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Text(text = title)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = description)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Priority: $priority")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskCardPreview() {
    Column {

        TaskCard(
            title = "Submit Assignment",
            description = "Complete Compose lab",
            priority = "High"
        )

        TaskCard(
            title = "Read Notes",
            description = "Study Kotlin basics",
            priority = "Medium"
        )

        TaskCard(
            title = "Relax",
            description = "Take a break",
            priority = "Low"
        )
    }
}