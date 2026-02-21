package com.omar.ejercicio5.domain.policy

import com.omar.ejercicio5.events.model.Activity

class DefaultOverlapPolicy : OverlapPolicy {
    override fun overlaps(a: Activity, b: Activity): Boolean {
        // solape si: start < otherEnd && end > otherStart
        return a.startMinute < b.endMinute && a.endMinute > b.startMinute
    }
}
