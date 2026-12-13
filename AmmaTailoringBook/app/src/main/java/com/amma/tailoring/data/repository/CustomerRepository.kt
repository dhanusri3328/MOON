package com.amma.tailoring.data.repository

import com.amma.tailoring.data.database.CustomerDao
import com.amma.tailoring.data.entity.Customer
import kotlinx.coroutines.flow.Flow

class CustomerRepository(private val dao: CustomerDao) {
    fun observeAll(): Flow<List<Customer>> = dao.observeAll()
    fun search(query: String): Flow<List<Customer>> = dao.search(query)
    fun observeCount(): Flow<Int> = dao.count()
    fun observeClothes(): Flow<Int> = dao.totalClothes()
    fun observeOrders(): Flow<Double> = dao.totalOrders()
    fun observePaid(): Flow<Double> = dao.totalPaid()
    suspend fun getById(id: String) = dao.getById(id)
    suspend fun insert(customer: Customer) = dao.insert(customer)
    suspend fun update(customer: Customer) = dao.update(customer)
    suspend fun delete(customer: Customer) = dao.delete(customer)
}
