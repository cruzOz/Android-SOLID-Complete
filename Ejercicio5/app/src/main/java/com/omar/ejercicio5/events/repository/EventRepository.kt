package com.omar.ejercicio5.events.repository

import com.omar.ejercicio5.events.model.Event

interface EventRepository {
    fun add(event: Event)
    fun getById(id: String): Event?
    fun getAll(): List<Event>
}
