package com.vego.delibery.core.network

import com.vego.delibery.features.customer.data.datasources.remote.model.OrderCreateRequestDto
import com.vego.delibery.features.customer.data.datasources.remote.model.OrderDto
import com.vego.delibery.features.delivery.data.datasources.remote.model.OrderAssignRequestDto
import com.vego.delibery.features.delivery.data.datasources.remote.model.OrderStatusUpdateRequestDto
import com.vego.delibery.features.user.data.datasources.remote.model.UserCreateDto
import com.vego.delibery.features.user.data.datasources.remote.model.UserDto
import com.vego.delibery.features.user.data.datasources.remote.model.UserLoginRequestDto
import com.vego.delibery.features.user.data.datasources.remote.model.UserLoginResponseDto
import retrofit2.http.*

interface DeliveryApi {

    // --- User Endpoints ---
    @POST("login")
    suspend fun login(@Body loginRequest: UserLoginRequestDto): UserLoginResponseDto

    @POST("register")
    suspend fun register(@Body userCreateDto: UserCreateDto): UserDto

    @GET("api/users/{id}")
    suspend fun getUser(@Path("id") id: Int): UserDto

    // --- Order Endpoints (Shared) ---

    @GET("api/orders")
    suspend fun getAllOrders(): List<OrderDto>

    @GET("api/orders/user/{userId}")
    suspend fun getOrdersByUser(@Path("userId") userId: Int): List<OrderDto>

    // --- Customer Endpoints ---
    @POST("api/orders")
    suspend fun createOrder(@Body orderCreateDto: OrderCreateRequestDto): OrderDto

    // --- Delivery Endpoints ---
    @PATCH("api/orders/{id}/status")
    suspend fun updateOrderStatus(@Path("id") orderId: Int, @Body statusUpdate: OrderStatusUpdateRequestDto): OrderDto

    @POST("api/orders/{id}/assign")
    suspend fun assignOrder(@Path("id") orderId: Int, @Body assignRequest: OrderAssignRequestDto): OrderDto
}
