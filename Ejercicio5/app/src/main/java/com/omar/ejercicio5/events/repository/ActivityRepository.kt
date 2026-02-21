package com.omar.ejercicio5.events.repository

import com.omar.ejercicio5.events.model.Activity

interface ActivityRepository {
    fun add(activity: Activity)
    fun getById(id: String): Activity?
    fun getByEvent(eventId: String): List<Activity>
    fun getAll(): List<Activity>
}
