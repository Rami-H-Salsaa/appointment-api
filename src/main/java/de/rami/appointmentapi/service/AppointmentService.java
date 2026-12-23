package de.rami.appointmentapi.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import de.rami.appointmentapi.dto.Appointment;
import org.springframework.stereotype.Service;

/**
 * Day 1: in-memory only on purpose. In week 1 you will replace this list
 * with PostgreSQL + JPA/Flyway (see the learning plan).
 */
@Service
public class AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>(
            List.of(
            new Appointment(1L, "John Doe", "Dr. Example",
                    LocalDateTime.now().plusDays(1).withHour(9).withMinute(0), 30),
            new Appointment(2L, "Jane Doe", "Dr. Example",
                    LocalDateTime.now().plusDays(1).withHour(10).withMinute(0), 30),

            new Appointment(3L, "Noor Agent", "ass. ",
                    LocalDateTime.now().plusDays(2).withHour(10).withMinute(0), 30)
            )

    );

    public List<Appointment> findAll() {
        return appointments;
    }

    public Optional<Appointment> findById(long id) {
        return appointments.stream().filter(t -> t.id() == id).findFirst();
    }

    public Appointment save( Appointment appointment) {

        Long  id = appointments.stream().mapToLong(Appointment::id).max().orElse(0L)+1;

        Appointment saved =  new Appointment(id, appointment.patientName(), appointment.doctorName(), appointment.start(), appointment.durationMinutes());
        appointments.add(saved);
        return saved;
    }


}
