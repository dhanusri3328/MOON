package com.amma.tailoring.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amma.tailoring.R
import com.amma.tailoring.ui.components.DashboardCard
import com.amma.tailoring.utils.CurrencyUtils
import com.amma.tailoring.viewmodel.DashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(onNavigate: (String) -> Unit, vm: DashboardViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    Scaffold(topBar = { CenterAlignedTopAppBar(title = {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Image(painterResource(R.drawable.ic_launcher), contentDescription = "Amma Tailoring Book logo", modifier = Modifier.size(44.dp))
            Text("அம்மா Tailoring / Amma Tailoring")
        }
    }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp).fillMaxSize(), Arrangement.spacedBy(12.dp)) {
            Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(12.dp)) {
                Button(onClick = { onNavigate("add_customer") }, modifier = Modifier.weight(1f).height(56.dp)) { Text("Add / சேர்") }
                OutlinedButton(onClick = { onNavigate("customers") }, modifier = Modifier.weight(1f).height(56.dp)) { Text("Customers") }
            }
            LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                item { DashboardCard("Customers / வாடிக்கையாளர்கள்", state.customerCount.toString()) }
                item { DashboardCard("Clothes / ஆடைகள்", state.clothCount.toString()) }
                item { DashboardCard("Orders / ஒட்டுதல்கள்", CurrencyUtils.format(state.orderAmount)) }
                item { DashboardCard("Received / பெற்றது", CurrencyUtils.format(state.moneyReceived)) }
                item { DashboardCard("Pending / நிலுவை", CurrencyUtils.format(state.pending)) }
                item { DashboardCard("Today / இன்று", CurrencyUtils.format(state.todayCollection)) }
                item { DashboardCard("Monthly Income", CurrencyUtils.format(state.monthlyIncome), Modifier) }
            }
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceEvenly) {
                TextButton(onClick = { onNavigate("reports") }) { Icon(Icons.Default.Assessment, null); Spacer(Modifier.width(4.dp)); Text("Reports") }
                TextButton(onClick = { onNavigate("backup") }) { Icon(Icons.Default.Backup, null); Spacer(Modifier.width(4.dp)); Text("Backup") }
                TextButton(onClick = { onNavigate("settings") }) { Icon(Icons.Default.Settings, null); Spacer(Modifier.width(4.dp)); Text("Settings") }
            }
        }
    }
}
