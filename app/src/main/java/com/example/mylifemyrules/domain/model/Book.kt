package com.example.mylifemyrules.domain.model

import java.util.UUID

data class Book(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val isRead: Boolean = false
)
