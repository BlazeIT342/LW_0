package com.example.lw_0

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    InteractiveTaskCardScreen()
                }
            }
        }
    }
}

@Composable
fun InteractiveTaskCardScreen() {
    var isTaskCompletedStatus by remember { mutableStateOf(false) }
    var buttonClickCounter by remember { mutableIntStateOf(0) }

    val taskTitleColor = if (isTaskCompletedStatus) Color.Gray else Color.Black
    val taskTitleDecoration =
        if (isTaskCompletedStatus) TextDecoration.LineThrough else TextDecoration.None
    val priorityIndicatorColor = if (isTaskCompletedStatus) Color.Green else Color.Red
    val actionButtonText = if (isTaskCompletedStatus) "Відмінити" else "Позначити виконаною"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .background(color = priorityIndicatorColor, shape = CircleShape)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Пріоритет: Високий")
                }

                Text(
                    text = "Вивчити мобільну розробку",
                    style = MaterialTheme.typography.headlineSmall,
                    color = taskTitleColor,
                    textDecoration = taskTitleDecoration,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Button(onClick = {
                    isTaskCompletedStatus = !isTaskCompletedStatus
                    buttonClickCounter++
                }, modifier = Modifier.fillMaxWidth()) {
                    Text(text = actionButtonText)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Натиснуто разів: $buttonClickCounter",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InteractiveTaskCardPreview() {
    MaterialTheme {
        InteractiveTaskCardScreen()
    }
}