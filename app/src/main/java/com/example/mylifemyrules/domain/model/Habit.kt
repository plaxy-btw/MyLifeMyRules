package com.example.mylifemyrules.domain.model

import java.util.UUID

data class Habit(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val isDone: Boolean = false
)
