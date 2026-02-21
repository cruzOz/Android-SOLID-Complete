package com.omar.ejercicio5.domain.policy

import com.omar.ejercicio5.events.model.Activity

interface OverlapPolicy {
    fun overlaps(a: Activity, b: Activity): Boolean
}
