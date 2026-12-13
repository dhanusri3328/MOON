package com.amma.tailoring.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amma.tailoring.data.entity.Customer
import com.amma.tailoring.utils.ClothingPricing
import com.amma.tailoring.utils.ClothingType
import com.amma.tailoring.utils.CurrencyUtils
import com.amma.tailoring.utils.DateUtils
import com.amma.tailoring.viewmodel.CustomerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCustomerScreen(onSaved: () -> Unit, onBack: () -> Unit, vm: CustomerViewModel = viewModel()) {
    val context = LocalContext.current
    var id by remember { mutableStateOf("C${System.currentTimeMillis().toString().takeLast(6)}") }
    var name by remember { mutableStateOf("") }
    var paid by remember { mutableStateOf("0") }
    var delivery by remember { mutableStateOf(System.currentTimeMillis() + 7L * 24 * 60 * 60 * 1000) }
    var notes by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var showDatePicker by remember { mutableStateOf(false) }
    var counts by remember { mutableStateOf(ClothingType.entries.associateWith { 0 }) }
    val prices = remember { ClothingPricing.read(context) }
    val total = ClothingPricing.total(counts, prices)

    Scaffold(topBar = { TopAppBar(title = { Text("Add Customer / புதியவர்") }, navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState()), Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(id, { id = it }, label = { Text("Customer ID") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(name, { name = it }, label = { Text("Name / பெயர்") }, modifier = Modifier.fillMaxWidth())
            Text("Clothing types / ஆடை வகைகள்", style = MaterialTheme.typography.titleMedium)
            ClothingType.entries.forEach { type ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(type.label, style = MaterialTheme.typography.titleSmall)
                        Text(CurrencyUtils.format(prices[type] ?: 0.0), style = MaterialTheme.typography.bodyMedium)
                    }
                    IconButton(onClick = { counts = counts + (type to ((counts[type] ?: 0) - 1).coerceAtLeast(0)) }) {
                        Icon(Icons.Default.Remove, contentDescription = "Remove one ${type.label}")
                    }
                    Text((counts[type] ?: 0).toString(), style = MaterialTheme.typography.titleMedium)
                    IconButton(onClick = { counts = counts + (type to ((counts[type] ?: 0) + 1)) }) {
                        Icon(Icons.Default.Add, contentDescription = "Add one ${type.label}")
                    }
                }
                HorizontalDivider()
            }
            Text("Total amount: ${CurrencyUtils.format(total)}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            OutlinedButton(onClick = { showDatePicker = true }, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Text("Delivery date: ${DateUtils.formatDate(delivery)}  •  Choose date")
            }
            OutlinedTextField(paid, { paid = it }, label = { Text("Advance / Amount paid") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(notes, { notes = it }, label = { Text("Notes") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Button(onClick = {
                val customer = Customer(
                    customerId = id.trim(),
                    name = name.trim(),
                    clothesCount = counts.values.sum(),
                    totalAmount = total,
                    amountPaid = paid.toDoubleOrNull() ?: -1.0,
                    deliveryDateMillis = delivery,
                    notes = notes.trim(),
                    sareeCount = counts[ClothingType.SAREE] ?: 0,
                    jacketCount = counts[ClothingType.JACKET] ?: 0,
                    liningJacketCount = counts[ClothingType.LINING_JACKET] ?: 0,
                    pavadaiCount = counts[ClothingType.PAVADAI] ?: 0,
                    nightyCount = counts[ClothingType.NIGHTY] ?: 0
                )
                vm.save(customer, onSuccess = { onSaved() }, onError = { error = it })
            }, modifier = Modifier.fillMaxWidth().height(56.dp)) { Text("Save Customer") }
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = delivery)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { delivery = it }
                    showDatePicker = false
                }) { Text("Select") }
            },
            dismissButton = { TextButton(onClick = { showDatePicker = false }) { Text("Cancel") } }
        ) { DatePicker(state = datePickerState) }
    }
}
