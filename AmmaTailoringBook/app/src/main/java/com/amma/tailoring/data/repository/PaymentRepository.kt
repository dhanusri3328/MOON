package com.amma.tailoring.data.repository

import com.amma.tailoring.data.database.CustomerDao
import com.amma.tailoring.data.database.PaymentDao
import com.amma.tailoring.data.entity.Payment
import kotlinx.coroutines.flow.Flow

class PaymentRepository(private val paymentDao: PaymentDao, private val customerDao: CustomerDao) {
    fun observeAll(): Flow<List<Payment>> = paymentDao.observeAll()
    fun observeForCustomer(id: String): Flow<List<Payment>> = paymentDao.observeForCustomer(id)
    fun observeCustomerPaid(id: String): Flow<Double> = paymentDao.totalForCustomer(id)
    fun sumBetween(from: Long, to: Long): Flow<Double> = paymentDao.sumBetween(from, to)

    suspend fun add(payment: Payment) {
        val customer = customerDao.getById(payment.customerId) ?: return
        if (payment.amount <= 0.0) throw IllegalArgumentException("Payment amount must be greater than zero")
        val paidAfterPayment = customer.amountPaid + payment.amount
        if (paidAfterPayment > customer.totalAmount) throw IllegalArgumentException("Payment exceeds the remaining balance")
        paymentDao.insert(payment)
        customerDao.update(customer.copy(amountPaid = paidAfterPayment))
    }

    suspend fun delete(payment: Payment) {
        val customer = customerDao.getById(payment.customerId) ?: return
        paymentDao.delete(payment)
        customerDao.update(customer.copy(amountPaid = (customer.amountPaid - payment.amount).coerceAtLeast(0.0)))
    }
}
