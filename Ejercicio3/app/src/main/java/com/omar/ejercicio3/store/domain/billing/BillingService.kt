package com.omar.ejercicio3.store.domain.billing

import com.omar.ejercicio3.store.domain.tax.TaxCalculator
import com.omar.ejercicio3.store.model.OrderItem

class BillingService(
    private val taxCalculator: TaxCalculator
) {
    fun subtotal(items: List<OrderItem>): Double = items.sumOf { it.lineTotal }

    fun tax(subtotal: Double): Double = taxCalculator.taxFor(subtotal)

    fun total(subtotal: Double, tax: Double): Double = subtotal + tax
}
