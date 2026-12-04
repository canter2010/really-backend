package com.barber.backend.appointment;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface AppointmentRepository extends JpaRepository<Appointment, Long>{
    
    List<Appointment> findByClientId(Long clientId);

    List<Appointment> findByStylistId(Long stylistId);

    List<Appointment> findByStatus(AppointmentStatus status);

    Optional<Appointment> findByIdAndClientId(
        Long appointmentId,
        Long clientId
    );

    boolean existsByStylistIdAndDateAndStatusNot(
        Long stylistId,
        LocalDateTime date,
        AppointmentStatus status
    );
}
