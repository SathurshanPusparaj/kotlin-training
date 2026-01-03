package com.projectx.kotlin.training

import kotlin.time.Clock

class UserService {
    fun createUser(username: String, email: String): User {
        require(username.isNotBlank()) { "Username cannot be blank" }
        require(email.contains("@")) { "Invalid email" }

        return User(
            id = generateId(),
            username = username,
            email = email,
            createdAt = Clock.System.now()
        )
    }

    private fun generateId(): String =
        "USR-" + System.currentTimeMillis()
}