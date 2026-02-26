package com.vego.delibery.features.user.data.datasources.remote.mapper

import com.vego.delibery.features.user.data.datasources.remote.model.UserDto
import com.vego.delibery.features.user.domain.entities.User
import com.vego.delibery.features.user.data.datasources.remote.model.UserLoginResponseDto


fun UserDto.toDomain(): User {
    return User(
        id = this.id,
        name = this.name,
        email = this.email,  // Agregar email
        lastname = this.lastname,  // Agregar lastname
        role = this.role ?: "user",  // Valor por defecto si es null
        address = this.address ?: "" // Valor por defecto si es null
    )
}

// Si necesitas mapear de UserLoginResponseDto a User
fun UserLoginResponseDto.toUserDomain(): User? {
    return this.user?.toDomain()
}