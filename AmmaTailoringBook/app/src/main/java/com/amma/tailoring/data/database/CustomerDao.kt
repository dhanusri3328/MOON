package com.amma.tailoring.data.database

import androidx.room.*
import com.amma.tailoring.data.entity.Customer
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao {
    @Query("SELECT * FROM customers ORDER BY createdAtMillis DESC")
    fun observeAll(): Flow<List<Customer>>

    @Query("SELECT * FROM customers WHERE customerId = :id")
    suspend fun getById(id: String): Customer?

    @Query("SELECT * FROM customers WHERE name LIKE '%' || :query || '%' OR customerId LIKE '%' || :query || '%' OR phone LIKE '%' || :query || '%' ORDER BY name")
    fun search(query: String): Flow<List<Customer>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(customer: Customer)

    @Update
    suspend fun update(customer: Customer)

    @Delete
    suspend fun delete(customer: Customer)

    @Query("SELECT COUNT(*) FROM customers")
    fun count(): Flow<Int>

    @Query("SELECT COALESCE(SUM(clothesCount), 0) FROM customers")
    fun totalClothes(): Flow<Int>

    @Query("SELECT COALESCE(SUM(totalAmount), 0) FROM customers")
    fun totalOrders(): Flow<Double>

    @Query("SELECT COALESCE(SUM(amountPaid), 0) FROM customers")
    fun totalPaid(): Flow<Double>
}
