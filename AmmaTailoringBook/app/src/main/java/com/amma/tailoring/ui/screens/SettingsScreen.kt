package com.amma.tailoring.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.amma.tailoring.utils.ClothingPricing
import com.amma.tailoring.utils.ClothingType
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var tamilEnglish by remember { mutableStateOf(true) }
    val prices = remember {
        mutableStateMapOf<ClothingType, String>().apply {
            ClothingPricing.read(context).forEach { (type, price) ->
                put(type, if (price == 0.0) "" else String.format(Locale.US, "%.2f", price).trimEnd('0').trimEnd('.'))
            }
        }
    }
    var error by remember { mutableStateOf<String?>(null) }
    var saved by remember { mutableStateOf(false) }
    Scaffold(topBar = { TopAppBar(title = { Text("Settings / அமைப்புகள்") }, navigationIcon = { TextButton(onClick = onBack) { Text("Back") } }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState()), Arrangement.spacedBy(16.dp)) {
            Text("Language / மொழி", style = MaterialTheme.typography.titleMedium)
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) { Text("Tamil + English") ; Switch(tamilEnglish, { tamilEnglish = it }) }
            HorizontalDivider()
            Text("Clothing prices / ஆடை விலைகள்", style = MaterialTheme.typography.titleMedium)
            Text("Set the tailoring price for one item of each type.", style = MaterialTheme.typography.bodyMedium)
            ClothingType.entries.forEach { type ->
                OutlinedTextField(
                    value = prices[type].orEmpty(),
                    onValueChange = { prices[type] = it; saved = false },
                    label = { Text("${type.label} price (₹)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            if (saved) Text("Prices saved / விலைகள் சேமிக்கப்பட்டன", color = MaterialTheme.colorScheme.primary)
            Button(onClick = {
                val parsed = ClothingType.entries.mapNotNull { type ->
                    val value = prices[type]?.toDoubleOrNull()
                    if (value != null && value.isFinite() && value >= 0.0) type to value else null
                }.toMap()
                if (parsed.size != ClothingType.entries.size) {
                    error = "Enter a valid price (0 or more) for every clothing type."
                    saved = false
                } else {
                    ClothingPricing.save(context, parsed)
                    error = null
                    saved = true
                }
            }, modifier = Modifier.fillMaxWidth().height(52.dp)) { Text("Save clothing prices") }
            Text("Offline mode")
            Text("No internet access is required.")
            Text("About", style = MaterialTheme.typography.titleMedium)
            Text("Amma Tailoring Book v1.1.0")
        }
    }
}
