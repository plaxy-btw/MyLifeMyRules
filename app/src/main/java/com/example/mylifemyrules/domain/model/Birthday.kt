package com.example.mylifemyrules.domain.model

import java.time.LocalDate
import java.util.UUID

data class Birthday(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val date: LocalDate
)
