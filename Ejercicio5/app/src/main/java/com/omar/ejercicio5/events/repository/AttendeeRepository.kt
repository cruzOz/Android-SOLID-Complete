package com.omar.ejercicio5.events.repository

import com.omar.ejercicio5.events.model.Attendee

interface AttendeeRepository {
    fun add(attendee: Attendee)
    fun getByEmail(email: String): Attendee?
    fun getAll(): List<Attendee>
}
