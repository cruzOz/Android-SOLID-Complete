package com.omar.ejercicio3.store.model

class Cart {
    private val items = linkedMapOf<String, Int>() // productId -> qty

    fun addProduct(product: Product, quantity: Int) {
        require(quantity > 0) { "quantity debe ser > 0" }
        items[product.id] = (items[product.id] ?: 0) + quantity
    }

    fun getItems(): Map<String, Int> = items.toMap()

    fun clear() = items.clear()
}
