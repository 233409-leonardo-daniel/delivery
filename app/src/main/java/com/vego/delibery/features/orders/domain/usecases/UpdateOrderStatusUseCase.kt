package com.vego.delibery.features.orders.domain.usecases

import com.vego.delibery.features.orders.domain.repositories.OrderRepository

class UpdateOrderStatusUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke(id: Int, status: String) = repository.updateOrderStatus(id, status)
}
