package de.rami.appointmentapi.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import de.rami.appointmentapi.domain.AppointmentEntity;
import de.rami.appointmentapi.dto.Appointment;
import de.rami.appointmentapi.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

/**
 * Day 1: in-memory only on purpose. In week 1 you will replace this list
 * with PostgreSQL + JPA/Flyway (see the learning plan).
 */
@Service
public class AppointmentService {


    private final AppointmentRepository repository;

    public AppointmentService(AppointmentRepository repository) {
        this.repository = repository;
    }


    public List<Appointment> findAll() {
        return repository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    public Optional<Appointment> findById(long id) {
        return repository.findById(id)
                .map(this::toDto);
    }

    public Appointment save(Appointment appointment) {
        AppointmentEntity entity = new AppointmentEntity(
                appointment.patientName(),
                appointment.doctorName(),
                appointment.start(),
                appointment.durationMinutes());
        AppointmentEntity saved = repository.save(entity);
        return toDto(saved);
    }

    private Appointment toDto(AppointmentEntity entity) {
        return new Appointment(
                entity.getId(),
                entity.getPatientName(),
                entity.getDoctorName(),
                entity.getStart(),
                entity.getDurationMinutes());
    }

}
