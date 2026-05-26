package tz.ac.suza.composebasicslab



import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentsScreen() {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Components")
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // ✅ Card
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "This is a Card")
                }
            }

            // ✅ Buttons
            Button(onClick = { }) {
                Text("Button")
            }

            OutlinedButton(onClick = { }) {
                Text("Outlined Button")
            }

            TextButton(onClick = { }) {
                Text("Text Button")
            }
        }
    }
}