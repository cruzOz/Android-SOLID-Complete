package com.omar.ejercicio3.store.model

data class Customer(
    val id: String,
    val name: String,
    val email: String,
    val purchaseHistory: MutableList<Order> = mutableListOf()
)

