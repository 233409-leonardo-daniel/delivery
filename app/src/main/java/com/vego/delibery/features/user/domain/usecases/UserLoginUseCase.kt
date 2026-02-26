package com.vego.delibery.features.user.domain.usecases

import com.vego.delibery.features.user.domain.entities.User
import com.vego.delibery.features.user.domain.repositories.UserRepository

class UserLoginUseCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(email: String, password: String): User {
        return userRepository.login(email, password)
    }
}