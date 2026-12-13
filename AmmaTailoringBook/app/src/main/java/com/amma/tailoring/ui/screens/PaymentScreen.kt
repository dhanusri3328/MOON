package com.amma.tailoring.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amma.tailoring.data.entity.Payment
import com.amma.tailoring.ui.components.PaymentCard
import com.amma.tailoring.viewmodel.PaymentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(customerId: String, onBack: () -> Unit, vm: PaymentViewModel = viewModel()) {
    val payments by vm.paymentsFor(customerId).collectAsState(initial = emptyList())
    var amount by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    Scaffold(topBar = { TopAppBar(title = { Text("Payments") }, navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(amount, { amount = it }, label = { Text("Payment amount") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(note, { note = it }, label = { Text("Note") }, modifier = Modifier.fillMaxWidth())
            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Button(onClick = {
                val value = amount.toDoubleOrNull()
                if (value == null) error = "Enter a valid amount" else vm.add(Payment(customerId = customerId, amount = value, paymentDateMillis = System.currentTimeMillis(), note = note.trim()), onSuccess = { amount = ""; note = ""; error = null }, onError = { error = it })
            }, modifier = Modifier.fillMaxWidth().height(56.dp)) { Text("Add Payment") }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(payments, key = { it.paymentId }) { payment -> PaymentCard(payment) { vm.delete(payment) } }
            }
        }
    }
}
