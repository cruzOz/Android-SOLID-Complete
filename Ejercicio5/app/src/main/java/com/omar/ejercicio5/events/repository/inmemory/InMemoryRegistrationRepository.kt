package com.omar.ejercicio5.events.repository.inmemory

import com.omar.ejercicio5.events.model.Registration
import com.omar.ejercicio5.events.repository.RegistrationRepository

class InMemoryRegistrationRepository : RegistrationRepository {
    private val data = mutableMapOf<String, Registration>()

    override fun add(registration: Registration) {
        data[registration.id] = registration
    }

    override fun removeById(registrationId: String): Boolean =
        data.remove(registrationId) != null

    override fun getAll(): List<Registration> = data.values.toList()

    override fun getByAttendee(email: String): List<Registration> =
        data.values.filter { it.attendeeEmail == email }

    override fun getByActivity(activityId: String): List<Registration> =
        data.values.filter { it.activityId == activityId }

    override fun exists(email: String, activityId: String): Boolean =
        data.values.any { it.attendeeEmail == email && it.activityId == activityId }
}
