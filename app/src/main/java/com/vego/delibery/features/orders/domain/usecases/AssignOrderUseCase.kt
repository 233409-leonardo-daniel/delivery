package com.vego.delibery.features.orders.domain.usecases

import com.vego.delibery.features.orders.domain.repositories.OrderRepository

class AssignOrderUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke(id: Int, deliveryId: Int) = repository.assignOrder(id, deliveryId)
}
