package com.vego.delibery.features.user.domain.entities

data class User(
    val id: Int,
    val name: String,
    val email: String,  // Asegurar que tenga email
    val lastname: String,  // Asegurar que tenga lastname
    val role: String,
    val address: String?
)