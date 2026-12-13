package com.amma.tailoring.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amma.tailoring.ui.components.DashboardCard
import com.amma.tailoring.ui.components.PaymentCard
import com.amma.tailoring.utils.CurrencyUtils
import com.amma.tailoring.viewmodel.ReportsViewModel
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(onBack: () -> Unit, vm: ReportsViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    val year by vm.year.collectAsState()
    val month by vm.month.collectAsState()
    val monthName = listOf("January","February","March","April","May","June","July","August","September","October","November","December")[month]
    Scaffold(topBar = { TopAppBar(title = { Text("Monthly Reports") }, navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                TextButton(onClick = vm::previousMonth) { Text("← Previous") }
                Text("$monthName $year", style = MaterialTheme.typography.titleMedium)
                TextButton(onClick = vm::nextMonth) { Text("Next →") }
            }
            DashboardCard("Customers", state.customers.toString())
            DashboardCard("Clothes", state.clothes.toString())
            DashboardCard("Order Value", CurrencyUtils.format(state.orderValue))
            DashboardCard("Collected", CurrencyUtils.format(state.collected))
            DashboardCard("Pending", CurrencyUtils.format(state.pending))
            Text("Payment History", style = MaterialTheme.typography.titleMedium)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.payments, key = { it.paymentId }) { PaymentCard(it) {} }
            }
        }
    }
}
