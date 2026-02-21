package com.omar.ejercicio5.events.repository.inmemory

import com.omar.ejercicio5.events.model.Activity
import com.omar.ejercicio5.events.repository.ActivityRepository

class InMemoryActivityRepository : ActivityRepository {
    private val data = mutableMapOf<String, Activity>()

    override fun add(activity: Activity) {
        data[activity.id] = activity
    }

    override fun getById(id: String): Activity? = data[id]

    override fun getByEvent(eventId: String): List<Activity> =
        data.values.filter { it.eventId == eventId }

    override fun getAll(): List<Activity> = data.values.toList()
}
