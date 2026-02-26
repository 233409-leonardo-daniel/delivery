package com.vego.delibery.features.orders.data.datasources.remote.mapper

import com.vego.delibery.features.orders.data.datasources.remote.model.OrderDto
import com.vego.delibery.features.orders.domain.entities.Order

fun OrderDto.toDomain(): Order {
    return Order(
        id = this.id,
        title = this.title,
        description = this.description,
        status = this.status,
        establishmentName = this.establishmentName,
        establishmentAddress = this.establishmentAddress,
        price = this.price,
        userId = this.userId,
        deliveryId = this.deliveryId,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}
