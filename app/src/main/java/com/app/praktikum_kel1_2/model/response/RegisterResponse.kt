package com.app.praktikum_kel1_2.model.response

data class RegisterResponse(
    val message: String,
    val user: RegisteredUser
)

data class RegisteredUser(
    val id: String,
    val email: String,
    val username: String
)
