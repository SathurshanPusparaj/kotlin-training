package com.projectx.kotlin.training

import kotlin.time.Instant

data class User(
    val id: String,
    val username: String,
    val email: String,
    val createdAt: Instant
)