package com.vego.delibery.core.network

import com.vego.delibery.features.orders.data.datasources.remote.model.OrderAssignDto
import com.vego.delibery.features.orders.data.datasources.remote.model.OrderCreateDto
import com.vego.delibery.features.orders.data.datasources.remote.model.OrderDto
import com.vego.delibery.features.orders.data.datasources.remote.model.OrderStatusUpdateDto
import com.vego.delibery.features.user.data.datasources.remote.model.UserCreateDto
import com.vego.delibery.features.user.data.datasources.remote.model.UserDto
import com.vego.delibery.features.user.data.datasources.remote.model.UserLoginResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.Field
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface DeliveryApi {
    // User endpoints
    @POST("login")
    suspend fun login(
        @Field("email") email: String,
        @Field("password") password: String
    ): UserLoginResponseDto

    @POST("register")
    suspend fun register(@Body userCreateDto: UserCreateDto): UserDto

    @GET("api/users")
    suspend fun getUsers(): List<UserDto>

    @GET("api/users/{id}")
    suspend fun getUser(@Path("id") id: Int): UserDto

    // Order endpoints
    @POST("api/orders")
    suspend fun createOrder(@Body orderCreateDto: OrderCreateDto): OrderDto

    @GET("api/orders")
    suspend fun getOrders(): List<OrderDto>

    @GET("api/orders/user/{userId}")
    suspend fun getOrdersByUser(@Path("userId") userId: Int): List<OrderDto>

    @GET("api/orders/{id}")
    suspend fun getOrder(@Path("id") id: Int): OrderDto

    @PATCH("api/orders/{id}/status")
    suspend fun updateOrderStatus(@Path("id") id: Int, @Body statusUpdateDto: OrderStatusUpdateDto): OrderDto

    @POST("api/orders/{id}/assign")
    suspend fun assignOrder(@Path("id") id: Int, @Body assignDto: OrderAssignDto): OrderDto

    @DELETE("api/orders/{id}")
    suspend fun deleteOrder(@Path("id") id: Int): Response<Unit>
}
