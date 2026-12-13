package com.amma.tailoring.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.amma.tailoring.data.entity.Payment
import com.amma.tailoring.utils.CurrencyUtils
import com.amma.tailoring.utils.DateUtils

@Composable
fun PaymentCard(payment: Payment, onDelete: () -> Unit) {
    ElevatedCard(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp).fillMaxWidth(), Arrangement.SpaceBetween) {
            Column(Modifier.weight(1f)) {
                Text(CurrencyUtils.format(payment.amount), style = MaterialTheme.typography.titleMedium)
                Text(DateUtils.formatDate(payment.paymentDateMillis))
                if (payment.note.isNotBlank()) Text(payment.note)
            }
            TextButton(onClick = onDelete) { Text("Delete") }
        }
    }
}
