package com.amma.tailoring.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.amma.tailoring.data.database.AppDatabase
import com.amma.tailoring.data.entity.Customer
import com.amma.tailoring.data.entity.Payment
import com.amma.tailoring.utils.DateUtils
import com.amma.tailoring.utils.DailyReport
import com.amma.tailoring.utils.ReportUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import java.util.Calendar

 data class ReportState(
    val customers: Int = 0,
    val clothes: Int = 0,
    val orderValue: Double = 0.0,
    val collected: Double = 0.0,
    val pending: Double = 0.0,
    val payments: List<Payment> = emptyList(),
    val dailyReports: List<DailyReport> = emptyList()
)

class ReportsViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    val year = MutableStateFlow(Calendar.getInstance().get(Calendar.YEAR))
    val month = MutableStateFlow(Calendar.getInstance().get(Calendar.MONTH))

    val state: StateFlow<ReportState> = combine(db.customerDao().observeAll(), db.paymentDao().observeAll(), year, month) { customers, payments, y, m ->
        val (from, to) = DateUtils.monthRange(y, m)
        val monthCustomers = customers.filter { it.createdAtMillis in from until to }
        val monthPayments = payments.filter { it.paymentDateMillis in from until to }
        val orderValue = monthCustomers.sumOf { it.totalAmount }
        val collected = monthPayments.sumOf { it.amount }
        ReportState(monthCustomers.size, monthCustomers.sumOf { it.clothesCount }, orderValue,
            collected, monthCustomers.sumOf { (it.totalAmount - it.amountPaid).coerceAtLeast(0.0) },
            monthPayments, ReportUtils.dailyBreakdown(customers, payments, y, m))
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ReportState())

    fun previousMonth() {
        val cal = Calendar.getInstance().apply { set(year.value, month.value, 1); add(Calendar.MONTH, -1) }
        year.value = cal.get(Calendar.YEAR); month.value = cal.get(Calendar.MONTH)
    }
    fun nextMonth() {
        val cal = Calendar.getInstance().apply { set(year.value, month.value, 1); add(Calendar.MONTH, 1) }
        year.value = cal.get(Calendar.YEAR); month.value = cal.get(Calendar.MONTH)
    }
}
