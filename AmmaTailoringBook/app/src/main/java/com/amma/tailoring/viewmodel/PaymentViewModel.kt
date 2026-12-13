package com.amma.tailoring.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.amma.tailoring.data.database.AppDatabase
import com.amma.tailoring.data.entity.Payment
import com.amma.tailoring.data.repository.PaymentRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PaymentViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val repository = PaymentRepository(db.paymentDao(), db.customerDao())

    val payments = repository.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    fun paymentsFor(customerId: String) = repository.observeForCustomer(customerId)

    fun add(payment: Payment, onSuccess: () -> Unit = {}, onError: (String) -> Unit = {}) = viewModelScope.launch {
        try { repository.add(payment); onSuccess() } catch (e: Exception) { onError(e.message ?: "Unable to add payment") }
    }

    fun delete(payment: Payment) = viewModelScope.launch { repository.delete(payment) }
}
