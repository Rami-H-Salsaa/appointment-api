package de.rami.appointmentapi.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class AppointmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String patientName;

    @Column(nullable = false)
    private String doctorName;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime start;

    @Column(nullable = false)
    private int durationMinutes;

    protected AppointmentEntity() {
    }

    public AppointmentEntity(String patientName, String doctorName,
                             LocalDateTime start, int durationMinutes) {
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.start = start;
        this.durationMinutes = durationMinutes;
    }

    public Long getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}