package com.vego.delibery.features.orders.data.repositories

import com.vego.delibery.core.network.DeliveryApi
import com.vego.delibery.features.orders.data.datasources.remote.mapper.toDomain
import com.vego.delibery.features.orders.data.datasources.remote.model.OrderAssignDto
import com.vego.delibery.features.orders.data.datasources.remote.model.OrderCreateDto
import com.vego.delibery.features.orders.data.datasources.remote.model.OrderStatusUpdateDto
import com.vego.delibery.features.orders.domain.entities.Order
import com.vego.delibery.features.orders.domain.repositories.OrderRepository

class OrderRepositoryImp(
    private val api: DeliveryApi
) : OrderRepository {
    override suspend fun createOrder(order: Order): Order {
        val orderCreateDto = OrderCreateDto(
            title = order.title,
            description = order.description,
            establishmentName = order.establishmentName,
            establishmentAddress = order.establishmentAddress,
            price = order.price,
            userId = order.userId
        )
        return api.createOrder(orderCreateDto).toDomain()
    }

    override suspend fun getOrders(): List<Order> {
        return api.getOrders().map { it.toDomain() }
    }

    override suspend fun getOrdersByUser(userId: Int): List<Order> {
        return api.getOrdersByUser(userId).map { it.toDomain() }
    }

    override suspend fun getOrder(id: Int): Order {
        return api.getOrder(id).toDomain()
    }

    override suspend fun updateOrderStatus(id: Int, status: String): Order {
        val statusUpdateDto = OrderStatusUpdateDto(status)
        return api.updateOrderStatus(id, statusUpdateDto).toDomain()
    }

    override suspend fun assignOrder(id: Int, deliveryId: Int): Order {
        val assignDto = OrderAssignDto(deliveryId)
        return api.assignOrder(id, assignDto).toDomain()
    }

    override suspend fun deleteOrder(id: Int) {
        api.deleteOrder(id)
    }
}
