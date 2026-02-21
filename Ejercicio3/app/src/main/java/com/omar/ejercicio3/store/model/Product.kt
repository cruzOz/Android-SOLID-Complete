package com.omar.ejercicio3.store.model

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    var stock: Int
)

