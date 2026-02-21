package com.omar.ejercicio3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.omar.ejercicio3.store.domain.billing.BillingService
import com.omar.ejercicio3.store.domain.store.StoreSystem
import com.omar.ejercicio3.store.domain.tax.FixedRateTaxCalculator
import com.omar.ejercicio3.store.model.Cart
import com.omar.ejercicio3.store.model.Customer
import com.omar.ejercicio3.store.model.Product
import com.omar.ejercicio3.store.repository.inmemory.InMemoryCustomerRepository
import com.omar.ejercicio3.store.repository.inmemory.InMemoryOrderRepository
import com.omar.ejercicio3.store.repository.inmemory.InMemoryProductRepository

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val productRepo = InMemoryProductRepository()
        val customerRepo = InMemoryCustomerRepository()
        val orderRepo = InMemoryOrderRepository()

        val taxCalc = FixedRateTaxCalculator(rate = 0.16)
        val billing = BillingService(taxCalculator = taxCalc)
        val store = StoreSystem(productRepo, customerRepo, orderRepo, billing)

        // Datos
        val p1 = Product(id = "P1", name = "Audífonos", price = 499.0, stock = 5)
        val p2 = Product(id = "P2", name = "Bocina", price = 1299.0, stock = 2)
        productRepo.add(p1)
        productRepo.add(p2)

        val c1 = Customer(id = "C1", name = "Omar", email = "omar@email.com")
        customerRepo.add(c1)

        // Carrito
        val cart = Cart()
        cart.addProduct(product = p1, quantity = 2)
        cart.addProduct(product = p2, quantity = 1)

        // Checkout + Logs
        try {
            val order = store.checkout(customerId = "C1", cart = cart)

            Log.d("TIENDA", "Orden creada: id=${order.id} subtotal=${order.subtotal} iva=${order.tax} total=${order.total}")
            Log.d("TIENDA", "Stock Audífonos: ${productRepo.getById("P1")?.stock}")
            Log.d("TIENDA", "Historial cliente: ${c1.purchaseHistory.size} orden(es)")
        } catch (e: Exception) {
            Log.e("TIENDA", "Error en checkout: ${e.message}", e)
        }

        setContent {
            MaterialTheme {
                Text("Ejercicio 3 Tienda (Revisa Logcat: TIENDA)")
            }
        }
    }
}


