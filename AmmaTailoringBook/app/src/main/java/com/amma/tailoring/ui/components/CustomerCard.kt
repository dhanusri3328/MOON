package com.amma.tailoring.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.amma.tailoring.data.entity.Customer
import com.amma.tailoring.utils.CurrencyUtils
import com.amma.tailoring.utils.DateUtils

@Composable
fun CustomerCard(customer: Customer, onClick: () -> Unit) {
    ElevatedCard(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(Modifier.padding(16.dp)) {
            Text(customer.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("${customer.customerId} • ${customer.clothesCount} clothes")
            Spacer(Modifier.height(4.dp))
            Text("Delivery: ${DateUtils.formatDate(customer.deliveryDateMillis)}")
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                Text("Paid: ${CurrencyUtils.format(customer.amountPaid)}")
                Text("Balance: ${CurrencyUtils.format(CurrencyUtils.remaining(customer.totalAmount, customer.amountPaid))}", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
