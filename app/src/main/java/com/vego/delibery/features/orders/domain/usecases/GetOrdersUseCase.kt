package com.vego.delibery.features.orders.domain.usecases

import com.vego.delibery.features.orders.domain.repositories.OrderRepository

class GetOrdersUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke() = repository.getOrders()
}
