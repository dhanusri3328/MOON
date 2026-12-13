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
import com.amma.tailoring.utils.DateUtils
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
        LazyColumn(
            modifier = Modifier.padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            item {
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    TextButton(onClick = vm::previousMonth) { Text("← Previous") }
                    Text("$monthName $year", style = MaterialTheme.typography.titleMedium)
                    TextButton(onClick = vm::nextMonth) { Text("Next →") }
                }
            }
            item { DashboardCard("Customers", state.customers.toString()) }
            item { DashboardCard("Clothes", state.clothes.toString()) }
            item { DashboardCard("Order Value", CurrencyUtils.format(state.orderValue)) }
            item { DashboardCard("Collected", CurrencyUtils.format(state.collected)) }
            item { DashboardCard("Pending", CurrencyUtils.format(state.pending)) }
            item { Text("Date-wise report / தேதி வாரியான அறிக்கை", style = MaterialTheme.typography.titleMedium) }
            if (state.dailyReports.isEmpty()) {
                item { Text("No orders or payments for this month.", style = MaterialTheme.typography.bodyMedium) }
            } else {
                items(state.dailyReports, key = { it.dateMillis }) { day ->
                    ElevatedCard(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(DateUtils.formatDate(day.dateMillis), style = MaterialTheme.typography.titleSmall)
                            Text("Customers: ${day.customerCount}  •  Clothes: ${day.clothesCount}")
                            Text("Orders: ${CurrencyUtils.format(day.orderValue)}  •  Collected: ${CurrencyUtils.format(day.collected)}")
                        }
                    }
                }
            }
            item { Text("Payment History / கட்டண வரலாறு", style = MaterialTheme.typography.titleMedium) }
            items(state.payments, key = { it.paymentId }) { PaymentCard(it) {} }
        }
    }
}
