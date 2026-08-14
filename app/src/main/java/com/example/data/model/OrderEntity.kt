package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customer_orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val tokenNumber: String,
    val customerName: String,
    val customerPhone: String,
    val serviceNameBn: String,
    val serviceNameEn: String,
    val details: String,
    val quantity: Int,
    val estimatedCost: Double,
    val status: OrderStatus = OrderStatus.PENDING,
    val orderTimestamp: Long = System.currentTimeMillis(),
    val isUrgent: Boolean = false,
    val photoCopies: Int = 0,
    val colorOption: String = "কালার (Color)",
    val paperSize: String = "A4"
)

enum class OrderStatus(val titleBn: String, val titleEn: String) {
    PENDING("অপেক্ষমান", "Pending"),
    PROCESSING("কাজ চলছে", "In Progress"),
    READY("ডেলিভারির জন্য তৈরি", "Ready for Pickup"),
    COMPLETED("সম্পূর্ণ", "Completed"),
    CANCELLED("বাতিল", "Cancelled")
}
