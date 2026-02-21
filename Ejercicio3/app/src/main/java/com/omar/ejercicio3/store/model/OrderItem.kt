package com.omar.ejercicio3.store.model

data class OrderItem(
    val productId: String,
    val name: String,
    val unitPrice: Double,
    val quantity: Int
) {
    val lineTotal: Double get() = unitPrice * quantity
}
