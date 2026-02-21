package com.omar.ejercicio3.store.exceptions

sealed class StoreException(message: String) : IllegalStateException(message)

class ProductNotFoundException(id: String) : StoreException("Producto no existe: $id")
class CustomerNotFoundException(id: String) : StoreException("Cliente no existe: $id")

class OutOfStockException(
    val productId: String,
    val requested: Int,
    val available: Int
) : StoreException("Sin stock para $productId. Pedido=$requested, Disponible=$available")
