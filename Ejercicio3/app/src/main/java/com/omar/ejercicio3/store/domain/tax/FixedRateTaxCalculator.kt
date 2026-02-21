package com.omar.ejercicio3.store.domain.tax

class FixedRateTaxCalculator(
    private val rate: Double
) : TaxCalculator {
    override fun taxFor(subtotal: Double): Double = subtotal * rate
}
