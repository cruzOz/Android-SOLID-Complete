package com.omar.ejercicio5.domain.policy

import com.omar.ejercicio5.events.model.Activity

interface CapacityPolicy {
    fun hasCapacity(activity: Activity, currentRegistrations: Int): Boolean
}
