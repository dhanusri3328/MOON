package com.amma.tailoring.data.database

import androidx.room.*
import com.amma.tailoring.data.entity.Payment
import kotlinx.coroutines.flow.Flow

@Dao
interface PaymentDao {
    @Insert
    suspend fun insert(payment: Payment): Long

    @Update
    suspend fun update(payment: Payment)

    @Delete
    suspend fun delete(payment: Payment)

    @Query("SELECT * FROM payments WHERE customerId = :customerId ORDER BY paymentDateMillis DESC")
    fun observeForCustomer(customerId: String): Flow<List<Payment>>

    @Query("SELECT * FROM payments ORDER BY paymentDateMillis DESC")
    fun observeAll(): Flow<List<Payment>>

    @Query("SELECT COALESCE(SUM(amount), 0) FROM payments WHERE customerId = :customerId")
    fun totalForCustomer(customerId: String): Flow<Double>

    @Query("SELECT COALESCE(SUM(amount), 0) FROM payments WHERE paymentDateMillis >= :from AND paymentDateMillis < :to")
    fun sumBetween(from: Long, to: Long): Flow<Double>
}
