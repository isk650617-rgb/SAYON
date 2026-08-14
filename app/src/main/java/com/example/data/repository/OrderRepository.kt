package com.example.data.repository

import com.example.data.db.OrderDao
import com.example.data.model.OrderEntity
import com.example.data.model.OrderStatus
import kotlinx.coroutines.flow.Flow

class OrderRepository(private val orderDao: OrderDao) {
    val allOrders: Flow<List<OrderEntity>> = orderDao.getAllOrders()
    val activeCount: Flow<Int> = orderDao.getActiveOrderCount()

    fun getOrdersByStatus(status: OrderStatus): Flow<List<OrderEntity>> {
        return orderDao.getOrdersByStatus(status)
    }

    suspend fun insertOrder(order: OrderEntity): Long {
        return orderDao.insertOrder(order)
    }

    suspend fun updateOrderStatus(orderId: Long, newStatus: OrderStatus) {
        orderDao.updateOrderStatus(orderId, newStatus)
    }

    suspend fun deleteOrder(order: OrderEntity) {
        orderDao.deleteOrder(order)
    }

    suspend fun deleteOrderById(id: Long) {
        orderDao.deleteOrderById(id)
    }
}
