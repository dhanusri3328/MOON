package com.amma.tailoring.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customers")
data class Customer(
    @PrimaryKey val customerId: String,
    val name: String,
    val phone: String = "",
    val clothesCount: Int,
    val totalAmount: Double,
    val amountPaid: Double,
    val deliveryDateMillis: Long,
    val notes: String = "",
    val createdAtMillis: Long = System.currentTimeMillis()
)
