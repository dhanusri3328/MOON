package com.amma.tailoring.ui.screens

import android.app.Activity
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.amma.tailoring.utils.BackupUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackupScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var message by remember { mutableStateOf("Data stays only on this device.") }
    val backupLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/octet-stream")) { uri ->
        uri?.let { message = if (BackupUtils.backupDatabase(context, it)) "Backup saved successfully" else "Backup failed" }
    }
    val restoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let { message = if (BackupUtils.restoreDatabase(context, it)) "Restore complete. Restart the app." else "Restore failed" }
    }
    Scaffold(topBar = { TopAppBar(title = { Text("Backup & Restore") }, navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), Arrangement.spacedBy(12.dp)) {
            Text(message)
            Button(onClick = { backupLauncher.launch("amma_tailoring_backup.db") }, Modifier.fillMaxWidth().height(56.dp)) { Text("Backup Database") }
            OutlinedButton(onClick = { restoreLauncher.launch(arrayOf("*/*")) }, Modifier.fillMaxWidth().height(56.dp)) { Text("Restore Database") }
        }
    }
}
