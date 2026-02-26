package com.vego.delibery.features.user.presentation.screens

import com.vego.delibery.features.user.domain.entities.User

data class LoginUIState(
    val email: String = "",      // Cambiar de name a email
    val password: String = "",
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false,
    val user: User? = null,
    val error: String? = null
)