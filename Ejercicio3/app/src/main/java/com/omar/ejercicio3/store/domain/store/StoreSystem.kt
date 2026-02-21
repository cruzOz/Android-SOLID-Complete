package com.omar.ejercicio3.store.domain.store

import com.omar.ejercicio3.store.domain.billing.BillingService
import com.omar.ejercicio3.store.exceptions.CustomerNotFoundException
import com.omar.ejercicio3.store.exceptions.OutOfStockException
import com.omar.ejercicio3.store.exceptions.ProductNotFoundException
import com.omar.ejercicio3.store.model.Cart
import com.omar.ejercicio3.store.model.Order
import com.omar.ejercicio3.store.model.OrderItem
import com.omar.ejercicio3.store.repository.CustomerRepository
import com.omar.ejercicio3.store.repository.OrderRepository
import com.omar.ejercicio3.store.repository.ProductRepository
import java.time.LocalDateTime

class StoreSystem(
    private val productRepo: ProductRepository,
    private val customerRepo: CustomerRepository,
    private val orderRepo: OrderRepository,
    private val billing: BillingService
) {

    fun checkout(customerId: String, cart: Cart): Order {
        val customer = customerRepo.getById(customerId) ?: throw CustomerNotFoundException(customerId)

        val orderItems = mutableListOf<OrderItem>()

        // 1) Verificar stock + preparar items
        for ((productId, qty) in cart.getItems()) {
            val product = productRepo.getById(productId) ?: throw ProductNotFoundException(productId)

            if (product.stock < qty) {
                throw OutOfStockException(productId, requested = qty, available = product.stock)
            }

            orderItems += OrderItem(
                productId = product.id,
                name = product.name,
                unitPrice = product.price,
                quantity = qty
            )
        }

        // 2) Descontar stock
        for (item in orderItems) {
            val product = productRepo.getById(item.productId) ?: throw ProductNotFoundException(item.productId)
            product.stock -= item.quantity
            productRepo.update(product)
        }

        // 3) Facturación
        val subtotal = billing.subtotal(orderItems)
        val tax = billing.tax(subtotal)
        val total = billing.total(subtotal, tax)

        val order = Order(
            customerId = customer.id,
            items = orderItems,
            date = LocalDateTime.now(),
            subtotal = subtotal,
            tax = tax,
            total = total
        )

        // 4) Guardar orden e historial del cliente
        orderRepo.add(order)
        customer.purchaseHistory.add(order)
        customerRepo.update(customer)

        cart.clear()
        return order
    }
}
