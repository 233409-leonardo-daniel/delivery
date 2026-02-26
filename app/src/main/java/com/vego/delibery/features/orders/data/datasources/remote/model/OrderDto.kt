package com.vego.delibery.features.orders.data.datasources.remote.model

import com.squareup.moshi.Json

data class OrderDto(
    val id: Int,
    val title: String,
    val description: String,
    val status: String,
    @Json(name = "establishmentName") val establishmentName: String,
    @Json(name = "establishmentAddress") val establishmentAddress: String,
    val price: Double,
    @Json(name = "userId") val userId: Int,
    @Json(name = "deliveryId") val deliveryId: Int?,
    @Json(name = "createdAt") val createdAt: String,
    @Json(name = "updatedAt") val updatedAt: String
)

data class OrderCreateDto(
    val title: String,
    val description: String,
    val establishmentName: String,
    val establishmentAddress: String,
    val price: Double,
    val userId: Int
)

data class OrderStatusUpdateDto(
    val status: String
)

data class OrderAssignDto(
    @Json(name = "deliveryId") val deliveryId: Int
)
