package com.barber.backend.appointment;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data 
public class AppointmentRequest {

    @NotNull (message = "Debe seleccionar un servicio")
    private Long serviceId;

    @NotNull(message = "Debe seleccionar un barbero")
    private Long stylistId;

    @NotNull(message = "Debe indicar la fecha de la cita")
    @Future (message = "La fecha debe ser futura")
    private LocalDateTime date;

    @Size (max = 500, message = "Las observaciones no pueden superar 500 caracteres")
    private String observations;
}