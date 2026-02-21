package com.omar.ejercicio3.store.model

import java.time.LocalDateTime
import java.util.UUID

data class Order(
    val id: String = UUID.randomUUID().toString(),
    val customerId: String,
    val items: List<OrderItem>,
    val date: LocalDateTime,
    val subtotal: Double,
    val tax: Double,
    val total: Double
)

