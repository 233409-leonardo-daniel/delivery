package com.vego.delibery.features.orders.domain.usecases

import com.vego.delibery.features.orders.domain.repositories.OrderRepository

class GetOrdersByUserUseCase(private val repository: OrderRepository) {
    suspend operator fun invoke(userId: Int) = repository.getOrdersByUser(userId)
}
