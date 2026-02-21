package com.omar.ejercicio3.store.repository.inmemory

import com.omar.ejercicio3.store.model.Order
import com.omar.ejercicio3.store.repository.OrderRepository

class InMemoryOrderRepository : OrderRepository {
    private val orders = mutableMapOf<String, Order>()

    override fun add(order: Order) {
        orders[order.id] = order
    }

    override fun getById(id: String): Order? = orders[id]

    override fun getAll(): List<Order> = orders.values.toList()
}
