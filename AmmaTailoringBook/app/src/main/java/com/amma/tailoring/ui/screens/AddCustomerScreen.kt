package com.amma.tailoring.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amma.tailoring.data.entity.Customer
import com.amma.tailoring.viewmodel.CustomerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCustomerScreen(onSaved: () -> Unit, onBack: () -> Unit, vm: CustomerViewModel = viewModel()) {
    var id by remember { mutableStateOf("C${System.currentTimeMillis().toString().takeLast(6)}") }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var clothes by remember { mutableStateOf("1") }
    var total by remember { mutableStateOf("") }
    var paid by remember { mutableStateOf("0") }
    var delivery by remember { mutableStateOf(System.currentTimeMillis() + 7L * 24 * 60 * 60 * 1000) }
    var notes by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Scaffold(topBar = { TopAppBar(title = { Text("Add Customer / புதியவர்") }, navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState()), Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(id, { id = it }, label = { Text("Customer ID") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(name, { name = it }, label = { Text("Name / பெயர்") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(phone, { phone = it }, label = { Text("Phone") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(clothes, { clothes = it }, label = { Text("Number of clothes") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(total, { total = it }, label = { Text("Total amount") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(paid, { paid = it }, label = { Text("Advance / Amount paid") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(notes, { notes = it }, label = { Text("Notes") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Button(onClick = {
                val customer = Customer(id.trim(), name.trim(), phone.trim(), clothes.toIntOrNull() ?: 0,
                    total.toDoubleOrNull() ?: -1.0, paid.toDoubleOrNull() ?: -1.0, delivery, notes.trim())
                vm.save(customer, onSuccess = { onSaved() }, onError = { error = it })
            }, modifier = Modifier.fillMaxWidth().height(56.dp)) { Text("Save Customer") }
        }
    }
}
