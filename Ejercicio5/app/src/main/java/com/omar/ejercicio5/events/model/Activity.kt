package com.omar.ejercicio5.events.model

data class Activity(
    val id: String,
    val eventId: String,
    val name: String,
    val speaker: String,
    val startMinute: Int, // minutos desde 00:00
    val endMinute: Int,   // minutos desde 00:00
    val capacity: Int
) {
    init {
        require(capacity >= 1) { "capacity debe ser >= 1" }
    }
}
