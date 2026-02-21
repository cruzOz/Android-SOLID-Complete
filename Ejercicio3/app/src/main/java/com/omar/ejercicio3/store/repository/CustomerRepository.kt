package com.omar.ejercicio3.store.repository

import com.omar.ejercicio3.store.model.Customer

interface CustomerRepository {
    fun add(customer: Customer)
    fun getById(id: String): Customer?
    fun getAll(): List<Customer>
    fun update(customer: Customer)
}

