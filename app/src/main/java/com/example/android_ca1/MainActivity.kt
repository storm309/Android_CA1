package com.example.android_ca1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FitnessScreenApp()
        }
    }
}

@Composable
fun FitnessScreenApp() {

    var selected by remember { mutableStateOf("All") }

    val activities = listOf(
        Activity("Steps", 0.7f),
        Activity("Calories", 0.5f),
        Activity("Distance", 0.3f)
    )

    Column(modifier = Modifier.padding(16.dp)) {

        FilterDropdown(selected) { selected = it }

        Spacer(modifier = Modifier.height(16.dp))

        ActivityList(activities)
    }
}

@Composable
fun FilterDropdown(selected: String, onSelect: (String) -> Unit) {

    var expanded by remember { mutableStateOf(false) }

    Box {
        Button(onClick = { expanded = true }) {
            Text(selected)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            listOf("All", "Steps", "Calories", "Distance").forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        onSelect(it)
                        expanded = false
                    }
                )
            }
        }
    }
}


@Composable
fun CustomProgressIndicator(progress: Float) {
    LinearProgressIndicator(
        progress = progress,
        modifier = Modifier
            .fillMaxWidth()
            .height(10.dp)
    )
}
@Composable
fun ActivityItem(activity: Activity) {

    Column(modifier = Modifier.padding(8.dp)) {

        Text(text = activity.name)

        Spacer(modifier = Modifier.height(8.dp))

        CustomProgressIndicator(activity.progress)
    }
}

