package com.vego.delibery.features.orders.domain.repositories

import com.vego.delibery.features.orders.domain.entities.Order

interface OrderRepository {
    suspend fun createOrder(order: Order): Order
    suspend fun getOrders(): List<Order>
    suspend fun getOrdersByUser(userId: Int): List<Order>
    suspend fun getOrder(id: Int): Order
    suspend fun updateOrderStatus(id: Int, status: String): Order
    suspend fun assignOrder(id: Int, deliveryId: Int): Order
    suspend fun deleteOrder(id: Int)
}
