package com.vego.delibery.features.orders.domain.usecases

import com.vego.delibery.features.orders.domain.repositories.OrderRepository

class GetOrderUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke(id: Int) = repository.getOrder(id)
}
