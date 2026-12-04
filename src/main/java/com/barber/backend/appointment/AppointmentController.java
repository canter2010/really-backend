package com.barber.backend.appointment;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor 
public class AppointmentController {

    private final AppointmentService appointmentService;


    // CREAR RESERVA
    @PostMapping 
    public ResponseEntity<AppointmentResponse> create(@Valid @RequestBody AppointmentRequest request, Authentication authentication) {

        AppointmentResponse response = appointmentService.create(
            request,
            authentication.getName()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    // LISTAR TODAS LAS RESERVAS
    @GetMapping
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<List<AppointmentResponse>> findAll() {

        return ResponseEntity.ok(
            appointmentService.findAll()
        );
    }


    // BUSCAR RESERVA POR ID
    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponse> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            appointmentService.findById(id)
        );
    }


    // LISTAR RESERVAS DEL CLIENTE
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<AppointmentResponse>> findByClient(
            @PathVariable Long clientId) {

        return ResponseEntity.ok(
            appointmentService.findByClient(clientId)
        );
    }


    // LISTAR RESERVAS DEL BARBERO
    @GetMapping("/stylist/{stylistId}")
    public ResponseEntity<List<AppointmentResponse>> findByStylist(
            @PathVariable Long stylistId) {

        return ResponseEntity.ok(
            appointmentService.findByStylist(stylistId)
        );
    }


    // ACTUALIZAR ESTADO
    @PatchMapping ("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'STYLIST')")
    public ResponseEntity<AppointmentResponse> updateStatus(
            @PathVariable Long id,
            @RequestBody AppointmentStatus status) {

        return ResponseEntity.ok(
            appointmentService.updateStatus(id, status)
        );
    }


    // CANCELAR RESERVA
    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> cancel(
            @PathVariable Long id,
            Authentication authentication) {

        appointmentService.cancel(
            id,
            authentication.getName()
        );

        return ResponseEntity.noContent().build();
    }
}
