package com.omar.ejercicio5.events.repository.inmemory

import com.omar.ejercicio5.events.model.Attendee
import com.omar.ejercicio5.events.repository.AttendeeRepository

class InMemoryAttendeeRepository : AttendeeRepository {
    private val data = mutableMapOf<String, Attendee>() // key=email

    override fun add(attendee: Attendee) {
        data[attendee.email] = attendee
    }

    override fun getByEmail(email: String): Attendee? = data[email]

    override fun getAll(): List<Attendee> = data.values.toList()
}
