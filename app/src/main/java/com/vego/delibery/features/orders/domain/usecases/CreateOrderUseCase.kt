package com.vego.delibery.features.orders.domain.usecases

import com.vego.delibery.features.orders.domain.entities.Order
import com.vego.delibery.features.orders.domain.repositories.OrderRepository

class CreateOrderUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke(order: Order) = repository.createOrder(order)
}
