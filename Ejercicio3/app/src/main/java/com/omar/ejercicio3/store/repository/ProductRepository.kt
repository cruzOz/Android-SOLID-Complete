package com.omar.ejercicio3.store.repository

import com.omar.ejercicio3.store.model.Product

interface ProductRepository {
    fun add(product: Product)
    fun getById(id: String): Product?
    fun getAll(): List<Product>
    fun update(product: Product)
}
