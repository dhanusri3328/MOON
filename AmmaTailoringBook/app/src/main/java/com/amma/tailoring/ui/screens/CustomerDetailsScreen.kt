package com.amma.tailoring.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amma.tailoring.data.entity.Customer
import com.amma.tailoring.ui.components.*
import com.amma.tailoring.utils.CurrencyUtils
import com.amma.tailoring.utils.DateUtils
import com.amma.tailoring.viewmodel.CustomerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerDetailsScreen(customerId: String, onBack: () -> Unit, onPayment: (String) -> Unit, vm: CustomerViewModel = viewModel()) {
    var customer by remember { mutableStateOf<Customer?>(null) }
    LaunchedEffect(customerId) { customer = vm.getById(customerId) }
    Scaffold(topBar = { TopAppBar(title = { Text("Customer Details") }, navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }) }) { padding ->
        customer?.let { c -> Column(Modifier.padding(padding).padding(16.dp), Arrangement.spacedBy(12.dp)) {
            Text(c.name, style = MaterialTheme.typography.headlineSmall)
            Text("ID: ${c.customerId}  •  Phone: ${c.phone}")
            Text("Clothes: ${c.clothesCount}")
            Text("Delivery: ${DateUtils.formatDate(c.deliveryDateMillis)}")
            if (c.notes.isNotBlank()) Text("Notes: ${c.notes}")
            DashboardCard("Total", CurrencyUtils.format(c.totalAmount))
            DashboardCard("Paid", CurrencyUtils.format(c.amountPaid))
            DashboardCard("Balance", CurrencyUtils.format(CurrencyUtils.remaining(c.totalAmount, c.amountPaid)))
            Button(onClick = { onPayment(c.customerId) }, Modifier.fillMaxWidth().height(56.dp)) { Text("Add Payment") }
            OutlinedButton(onClick = { vm.delete(c); onBack() }, Modifier.fillMaxWidth()) { Text("Delete Customer") }
        } } ?: Box(Modifier.padding(padding).fillMaxSize()) { CircularProgressIndicator() }
    }
}
