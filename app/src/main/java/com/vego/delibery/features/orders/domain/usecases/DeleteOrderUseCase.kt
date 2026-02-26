package com.vego.delibery.features.orders.domain.usecases

import com.vego.delibery.features.orders.domain.repositories.OrderRepository

class DeleteOrderUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke(id: Int) = repository.deleteOrder(id)
}
