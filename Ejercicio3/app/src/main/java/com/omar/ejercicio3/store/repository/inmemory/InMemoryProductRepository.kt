package com.omar.ejercicio3.store.repository.inmemory

import com.omar.ejercicio3.store.model.Product
import com.omar.ejercicio3.store.repository.ProductRepository

class InMemoryProductRepository : ProductRepository {
    private val products = mutableMapOf<String, Product>()

    override fun add(product: Product) {
        products[product.id] = product
    }

    override fun getById(id: String): Product? = products[id]

    override fun getAll(): List<Product> = products.values.toList()

    override fun update(product: Product) {
        products[product.id] = product
    }
}
