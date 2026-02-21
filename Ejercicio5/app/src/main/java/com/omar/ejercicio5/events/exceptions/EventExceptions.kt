package com.omar.ejercicio5.events.exceptions

class EventNotFoundException(eventId: String) : RuntimeException("Evento no encontrado: $eventId")
class ActivityNotFoundException(activityId: String) : RuntimeException("Actividad no encontrada: $activityId")
class AttendeeNotFoundException(email: String) : RuntimeException("Asistente no encontrado: $email")

class InvalidTimeRangeException : RuntimeException("Rango de horario inválido (inicio debe ser < fin).")
class CapacityFullException(activityId: String) : RuntimeException("Cupo lleno para actividad: $activityId")
class OverlappingActivitiesException : RuntimeException("El asistente ya tiene una actividad que se solapa.")
class AlreadyRegisteredException : RuntimeException("El asistente ya está inscrito en esa actividad.")
