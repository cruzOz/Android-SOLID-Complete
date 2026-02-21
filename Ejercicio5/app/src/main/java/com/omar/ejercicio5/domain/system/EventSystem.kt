package com.omar.ejercicio5.domain.system

import com.omar.ejercicio5.domain.policy.CapacityPolicy
import com.omar.ejercicio5.domain.policy.OverlapPolicy
import com.omar.ejercicio5.events.exceptions.*
import com.omar.ejercicio5.events.model.Activity
import com.omar.ejercicio5.events.model.Registration
import com.omar.ejercicio5.events.repository.ActivityRepository
import com.omar.ejercicio5.events.repository.AttendeeRepository
import com.omar.ejercicio5.events.repository.EventRepository
import com.omar.ejercicio5.events.repository.RegistrationRepository

class EventSystem(
    private val eventRepo: EventRepository,
    private val activityRepo: ActivityRepository,
    private val attendeeRepo: AttendeeRepository,
    private val registrationRepo: RegistrationRepository,
    private val overlapPolicy: OverlapPolicy,
    private val capacityPolicy: CapacityPolicy
) {

    fun register(attendeeEmail: String, activityId: String): Registration {
        val attendee = attendeeRepo.getByEmail(attendeeEmail) ?: throw AttendeeNotFoundException(attendeeEmail)
        val activity = activityRepo.getById(activityId) ?: throw ActivityNotFoundException(activityId)
        eventRepo.getById(activity.eventId) ?: throw EventNotFoundException(activity.eventId)

        if (activity.startMinute >= activity.endMinute) throw InvalidTimeRangeException()

        if (registrationRepo.exists(attendee.email, activity.id)) throw AlreadyRegisteredException()

        val current = registrationRepo.getByActivity(activity.id).size
        if (!capacityPolicy.hasCapacity(activity, current)) throw CapacityFullException(activity.id)

        // validar solape con actividades ya inscritas del mismo evento
        val regs = registrationRepo.getByAttendee(attendee.email)
        val attendeeActivities = regs.mapNotNull { activityRepo.getById(it.activityId) }
            .filter { it.eventId == activity.eventId }

        val hasOverlap = attendeeActivities.any { overlapPolicy.overlaps(it, activity) }
        if (hasOverlap) throw OverlappingActivitiesException()

        val regId = "${attendee.email}-${activity.id}"
        val reg = Registration(id = regId, attendeeEmail = attendee.email, activityId = activity.id)
        registrationRepo.add(reg)
        return reg
    }

    fun cancelRegistration(registrationId: String): Boolean {
        return registrationRepo.removeById(registrationId)
    }

    fun scheduleForAttendee(attendeeEmail: String): List<Activity> {
        attendeeRepo.getByEmail(attendeeEmail) ?: throw AttendeeNotFoundException(attendeeEmail)
        return registrationRepo.getByAttendee(attendeeEmail)
            .mapNotNull { activityRepo.getById(it.activityId) }
            .sortedBy { it.startMinute }
    }

    fun rosterForActivity(activityId: String): List<String> {
        activityRepo.getById(activityId) ?: throw ActivityNotFoundException(activityId)
        return registrationRepo.getByActivity(activityId)
            .map { it.attendeeEmail }
            .sorted()
    }

    fun minutesToHHmm(min: Int): String {
        val h = min / 60
        val m = min % 60
        return "%02d:%02d".format(h, m)
    }
}
