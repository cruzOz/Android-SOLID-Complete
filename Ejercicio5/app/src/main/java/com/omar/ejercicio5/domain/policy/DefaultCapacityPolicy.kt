package com.omar.ejercicio5.domain.policy

import com.omar.ejercicio5.events.model.Activity

class DefaultCapacityPolicy : CapacityPolicy {
    override fun hasCapacity(activity: Activity, currentRegistrations: Int): Boolean {
        return currentRegistrations < activity.capacity
    }
}
