package com.amma.tailoring.utils

import com.amma.tailoring.data.entity.Customer
import com.amma.tailoring.data.entity.Payment
import java.util.Calendar

data class DailyReport(
    val dateMillis: Long,
    val customerCount: Int,
    val clothesCount: Int,
    val orderValue: Double,
    val collected: Double
)

object ReportUtils {
    fun dailyBreakdown(customers: List<Customer>, payments: List<Payment>, year: Int, month: Int): List<DailyReport> {
        val (from, to) = DateUtils.monthRange(year, month)
        val monthlyCustomers = customers.filter { it.createdAtMillis in from until to }
        val monthlyPayments = payments.filter { it.paymentDateMillis in from until to }
        val customersByDay = monthlyCustomers.groupBy { dayStart(it.createdAtMillis) }
        val paymentsByDay = monthlyPayments.groupBy { dayStart(it.paymentDateMillis) }

        return (customersByDay.keys + paymentsByDay.keys).distinct().sortedDescending().map { day ->
            val dayCustomers = customersByDay[day].orEmpty()
            val dayPayments = paymentsByDay[day].orEmpty()
            DailyReport(
                dateMillis = day,
                customerCount = dayCustomers.size,
                clothesCount = dayCustomers.sumOf { it.clothesCount },
                orderValue = dayCustomers.sumOf { it.totalAmount },
                collected = dayPayments.sumOf { it.amount }
            )
        }
    }

    private fun dayStart(timeMillis: Long): Long = Calendar.getInstance().apply {
        timeInMillis = timeMillis
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
}