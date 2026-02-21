package com.omar.ejercicio3.store.domain.tax

interface TaxCalculator {
    fun taxFor(subtotal: Double): Double
}
