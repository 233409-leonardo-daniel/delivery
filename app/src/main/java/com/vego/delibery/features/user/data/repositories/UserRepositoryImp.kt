package com.vego.delibery.features.user.data.repositories

import com.vego.delibery.core.network.DeliveryApi
import com.vego.delibery.features.user.data.datasources.remote.mapper.toDomain
import com.vego.delibery.features.user.data.datasources.remote.model.UserCreateDto
import com.vego.delibery.features.user.data.datasources.remote.model.UserLoginRequestDto
import com.vego.delibery.features.user.domain.entities.User
import com.vego.delibery.features.user.domain.repositories.UserRepository
import javax.inject.Inject

class UserRepositoryImp @Inject constructor(
    private val deliveryApi: DeliveryApi
) : UserRepository {

    override suspend fun register(
        name: String,
        email: String,
        password: String,
        lastname: String,
        role: String,
        address: String?
    ): User {
        val userCreateDto = UserCreateDto(
            name = "$name $lastname",
            email = email,
            password = password,
            role = role,
            address = address
        )

        val userDto = deliveryApi.register(userCreateDto)
        return userDto.toDomain()
    }

    override suspend fun login(email: String, password: String): User {
        val loginRequest = UserLoginRequestDto(email = email, password = password)
        val loginResponse = deliveryApi.login(loginRequest)
        return loginResponse.user?.toDomain()
            ?: throw Exception("Usuario no encontrado en la respuesta")
    }

    override suspend fun getUser(id: Int): User {
        val userDto = deliveryApi.getUser(id)
        return userDto.toDomain()
    }

    override suspend fun isUserLoggedIn(): Boolean {
        // TODO: Implementar lógica con DataStore
        return false
    }
}
