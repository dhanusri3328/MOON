package com.amma.tailoring.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.amma.tailoring.data.database.AppDatabase
import com.amma.tailoring.data.entity.Customer
import com.amma.tailoring.data.entity.Payment
import com.amma.tailoring.data.repository.CustomerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CustomerViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val repository = CustomerRepository(db.customerDao())
    private val query = MutableStateFlow("")
    val customers = query.flatMapLatest { if (it.isBlank()) repository.observeAll() else repository.search(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSearch(value: String) { query.value = value }

    suspend fun getById(id: String): Customer? = repository.getById(id)

    fun save(customer: Customer, onSuccess: () -> Unit = {}, onError: (String) -> Unit = {}) = viewModelScope.launch {
        try {
            if (customer.customerId.isBlank() || customer.name.isBlank()) throw IllegalArgumentException("ID and name are required")
            if (customer.clothesCount <= 0) throw IllegalArgumentException("Enter at least one cloth")
            if (customer.totalAmount < 0) throw IllegalArgumentException("Invalid total amount")
            if (customer.amountPaid < 0 || customer.amountPaid > customer.totalAmount) throw IllegalArgumentException("Invalid paid amount")
            repository.insert(customer)
            if (customer.amountPaid > 0.0) {
                db.paymentDao().insert(Payment(customerId = customer.customerId, amount = customer.amountPaid,
                    paymentDateMillis = System.currentTimeMillis(), note = "Advance payment"))
            }
            onSuccess()
        } catch (e: Exception) { onError(e.message ?: "Unable to save customer") }
    }

    fun update(customer: Customer, onError: (String) -> Unit = {}) = viewModelScope.launch {
        try { repository.update(customer) } catch (e: Exception) { onError(e.message ?: "Unable to update customer") }
    }

    fun delete(customer: Customer) = viewModelScope.launch { repository.delete(customer) }
}
