package com.vego.delibery.core.di

import android.content.Context
import com.vego.delibery.core.network.DeliveryApi
import com.vego.delibery.features.orders.data.repositories.OrderRepositoryImp
import com.vego.delibery.features.orders.domain.repositories.OrderRepository
import com.vego.delibery.features.orders.domain.usecases.*
import com.vego.delibery.features.user.data.repositories.UserRepositoryImp
import com.vego.delibery.features.user.domain.repositories.UserRepository
import com.vego.delibery.features.user.domain.usecases.UserLoginUseCase
import com.vego.delibery.features.user.domain.usecases.UserRegisterUseCase
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class AppContainer(context: Context) {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("http://10.0.2.2:8080/")
        .addConverterFactory(MoshiConverterFactory.create())
        .build()

    val deliveryApi: DeliveryApi by lazy {
        retrofit.create(DeliveryApi::class.java)
    }

    // User dependencies
    val userRepository: UserRepository by lazy {
        UserRepositoryImp(deliveryApi)
    }

    val userLoginUseCase: UserLoginUseCase by lazy {
        UserLoginUseCase(userRepository)
    }

    val userRegisterUseCase: UserRegisterUseCase by lazy {
        UserRegisterUseCase(userRepository)
    }

    // Order dependencies
    val orderRepository: OrderRepository by lazy {
        OrderRepositoryImp(deliveryApi)
    }

    val createOrderUseCase: CreateOrderUseCase by lazy {
        CreateOrderUseCase(orderRepository)
    }

    val getOrdersUseCase: GetOrdersUseCase by lazy {
        GetOrdersUseCase(orderRepository)
    }

    val getOrdersByUserUseCase: GetOrdersByUserUseCase by lazy {
        GetOrdersByUserUseCase(orderRepository)
    }

    val getOrderUseCase: GetOrderUseCase by lazy {
        GetOrderUseCase(orderRepository)
    }

    val updateOrderStatusUseCase: UpdateOrderStatusUseCase by lazy {
        UpdateOrderStatusUseCase(orderRepository)
    }

    val assignOrderUseCase: AssignOrderUseCase by lazy {
        AssignOrderUseCase(orderRepository)
    }

    val deleteOrderUseCase: DeleteOrderUseCase by lazy {
        DeleteOrderUseCase(orderRepository)
    }
}
