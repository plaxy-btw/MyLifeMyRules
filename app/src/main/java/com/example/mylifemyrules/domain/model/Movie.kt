package com.example.mylifemyrules.domain.model

import java.util.UUID

data class Movie(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val isWatched: Boolean = false
)
