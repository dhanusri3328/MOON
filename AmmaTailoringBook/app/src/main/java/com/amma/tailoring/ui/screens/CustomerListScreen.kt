package com.amma.tailoring.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amma.tailoring.ui.components.CustomerCard
import com.amma.tailoring.viewmodel.CustomerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerListScreen(onBack: () -> Unit, onCustomer: (String) -> Unit, vm: CustomerViewModel = viewModel()) {
    val customers by vm.customers.collectAsState()
    var search by remember { mutableStateOf("") }
    Scaffold(topBar = { TopAppBar(title = { Text("Customers / வாடிக்கையாளர்கள்") }, navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(value = search, onValueChange = { search = it; vm.setSearch(it) }, label = { Text("Search name / ID") }, modifier = Modifier.fillMaxWidth())
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(customers, key = { it.customerId }) { customer -> CustomerCard(customer) { onCustomer(customer.customerId) } }
            }
        }
    }
}
