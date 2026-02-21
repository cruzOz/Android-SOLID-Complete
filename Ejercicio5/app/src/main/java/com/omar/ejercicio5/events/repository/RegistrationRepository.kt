package com.omar.ejercicio5.events.repository

import com.omar.ejercicio5.events.model.Registration

interface RegistrationRepository {
    fun add(registration: Registration)
    fun removeById(registrationId: String): Boolean

    fun getAll(): List<Registration>
    fun getByAttendee(email: String): List<Registration>
    fun getByActivity(activityId: String): List<Registration>
    fun exists(email: String, activityId: String): Boolean
}
