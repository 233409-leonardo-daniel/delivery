package com.vego.delibery.features.orders.domain.entities

data class Order(
    val id: Int,
    val title: String,
    val description: String,
    val status: String,
    val establishmentName: String,
    val establishmentAddress: String,
    val price: Double,
    val userId: Int,
    val deliveryId: Int?,
    val createdAt: String,
    val updatedAt: String
)
