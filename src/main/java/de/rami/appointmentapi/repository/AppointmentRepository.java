package de.rami.appointmentapi.repository;

import de.rami.appointmentapi.domain.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository
        extends JpaRepository<AppointmentEntity, Long> {
}