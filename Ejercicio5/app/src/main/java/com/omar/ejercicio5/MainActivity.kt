package com.omar.ejercicio5

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.omar.ejercicio5.domain.policy.DefaultCapacityPolicy
import com.omar.ejercicio5.domain.policy.DefaultOverlapPolicy
import com.omar.ejercicio5.domain.system.EventSystem
import com.omar.ejercicio5.events.model.Activity
import com.omar.ejercicio5.events.model.Attendee
import com.omar.ejercicio5.events.model.Event
import com.omar.ejercicio5.events.repository.inmemory.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val eventRepo = InMemoryEventRepository()
        val activityRepo = InMemoryActivityRepository()
        val attendeeRepo = InMemoryAttendeeRepository()
        val regRepo = InMemoryRegistrationRepository()

        val system = EventSystem(
            eventRepo = eventRepo,
            activityRepo = activityRepo,
            attendeeRepo = attendeeRepo,
            registrationRepo = regRepo,
            overlapPolicy = DefaultOverlapPolicy(),
            capacityPolicy = DefaultCapacityPolicy()
        )

        // Datos
        eventRepo.add(Event("E1", "Tech Day", "2026-03-10"))

        // Actividades (minutos)
        activityRepo.add(Activity("A1", "E1", "Kotlin Basics", "Ing. Pérez", 9 * 60, 10 * 60, capacity = 2))
        activityRepo.add(Activity("A2", "E1", "Android Studio Tips", "Mtra. López", 9 * 60 + 30, 10 * 60 + 30, capacity = 10))
        activityRepo.add(Activity("A3", "E1", "SOLID en práctica", "Omar Cruz", 10 * 60 + 30, 11 * 60 + 30, capacity = 1))

        attendeeRepo.add(Attendee("Omar Cruz", "omar@mail.com"))
        attendeeRepo.add(Attendee("Hiram", "hiram@mail.com"))

        try {
            val r1 = system.register("omar@mail.com", "A1")
            Log.d("EVENTOS", "Inscrito OK: ${r1.id}")

            // debe fallar por solape (A2 solapa con A1)
            system.register("omar@mail.com", "A2")
        } catch (e: Exception) {
            Log.d("EVENTOS", "Esperado: ${e.message}")
        }

        try {
            val r2 = system.register("omar@mail.com", "A3")
            Log.d("EVENTOS", "Inscrito OK: ${r2.id}")

            // debe fallar por cupo (A3 capacity=1)
            system.register("hiram@mail.com", "A3")
        } catch (e: Exception) {
            Log.d("EVENTOS", "Esperado: ${e.message}")
        }

        val schedule = system.scheduleForAttendee("omar@mail.com")
        Log.d("EVENTOS", "Cronograma Omar:")
        schedule.forEach {
            Log.d(
                "EVENTOS",
                " - ${it.name} ${system.minutesToHHmm(it.startMinute)}-${system.minutesToHHmm(it.endMinute)}"
            )
        }

        Log.d("EVENTOS", "Asistentes en A1: ${system.rosterForActivity("A1")}")

        setContent {
            MaterialTheme {
                Text("Ejercicio 5 - Eventos (revisa Logcat: EVENTOS)")
            }
        }
    }
}
