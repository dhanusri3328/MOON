package com.amma.tailoring.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBack: () -> Unit) {
    var tamilEnglish by remember { mutableStateOf(true) }
    Scaffold(topBar = { TopAppBar(title = { Text("Settings / அமைப்புகள்") }, navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), Arrangement.spacedBy(16.dp)) {
            Text("Language / மொழி", style = MaterialTheme.typography.titleMedium)
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) { Text("Tamil + English") ; Switch(tamilEnglish, { tamilEnglish = it }) }
            Divider()
            Text("Offline mode")
            Text("No internet access is required.")
            Text("About", style = MaterialTheme.typography.titleMedium)
            Text("Amma Tailoring Book v1.0")
        }
    }
}
