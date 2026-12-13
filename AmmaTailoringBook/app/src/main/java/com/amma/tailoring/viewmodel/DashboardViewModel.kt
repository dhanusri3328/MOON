package com.amma.tailoring.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.amma.tailoring.data.database.AppDatabase
import com.amma.tailoring.data.repository.CustomerRepository
import com.amma.tailoring.data.repository.PaymentRepository
import com.amma.tailoring.utils.DateUtils
import com.amma.tailoring.utils.CurrencyUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted

data class DashboardState(
    val customerCount: Int = 0,
    val clothCount: Int = 0,
    val orderAmount: Double = 0.0,
    val moneyReceived: Double = 0.0,
    val pending: Double = 0.0,
    val todayCollection: Double = 0.0,
    val monthlyIncome: Double = 0.0
)

class DashboardViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val customerRepository = CustomerRepository(db.customerDao())
    private val paymentRepository = PaymentRepository(db.paymentDao(), db.customerDao())

    val state: StateFlow<DashboardState> = combine(
        customerRepository.observeCount(), customerRepository.observeClothes(),
        customerRepository.observeOrders(), customerRepository.observePaid()
    ) { count, clothes, orders, paid ->
        val today = DateUtils.todayRange()
        DashboardState(count, clothes, orders, paid, CurrencyUtils.remaining(orders, paid), 0.0, 0.0)
    }.combine(paymentRepository.sumBetween(DateUtils.todayRange().first, DateUtils.todayRange().second)) { state, today ->
        state.copy(todayCollection = today)
    }.combine(paymentRepository.sumBetween(DateUtils.monthRange(java.util.Calendar.getInstance().get(java.util.Calendar.YEAR), java.util.Calendar.getInstance().get(java.util.Calendar.MONTH)).first,
        DateUtils.monthRange(java.util.Calendar.getInstance().get(java.util.Calendar.YEAR), java.util.Calendar.getInstance().get(java.util.Calendar.MONTH)).second)) { state, month ->
        state.copy(monthlyIncome = month)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DashboardState())
}
