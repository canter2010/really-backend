package com.barber.backend.appointment;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class AppointmentResponse {

    private Long id;

    private LocalDateTime date;

    private AppointmentStatus status;

    private String observations;

    private Long serviceId;

    private String serviceName;

    private Long clientId;

    private String clientName;

    private Long stylistId;

    private String stylistName;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}