package com.barber.backend.appointment;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.barber.backend.serviceItem.ServiceItem;
import com.barber.backend.serviceItem.ServiceItemRepository;
import com.barber.backend.user.Role;
import com.barber.backend.user.User;
import com.barber.backend.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final ServiceItemRepository serviceItemRepository;

    // CREAR RESERVA
    @Transactional 
    public AppointmentResponse create(
            AppointmentRequest request,
            String username) {

        // Validar fecha
        if (!request.getDate().isAfter(LocalDateTime.now())) {
            throw new RuntimeException(
                "La fecha de la cita debe ser futura"
            );
        }

        // Obtener cliente autenticado
        User client = userRepository.findByUsername(username)
            .orElseThrow(() ->
                new RuntimeException("Cliente no encontrado")
            );

        // Validar rol del cliente
        if (client.getRole() != Role.PUBLIC) {
            throw new RuntimeException(
                "Solo los clientes pueden realizar reservas"
            );
        }

        // Obtener barbero
        User stylist = userRepository.findById(request.getStylistId())
            .orElseThrow(() ->
                new RuntimeException("Barbero no encontrado")
            );

        // Validar rol del barbero
        if (stylist.getRole() != Role.STYLIST) {
            throw new RuntimeException(
                "El usuario seleccionado no es un barbero"
            );
        }

        // Obtener servicio
        ServiceItem service = serviceItemRepository
            .findById(request.getServiceId())
            .orElseThrow(() ->
                new RuntimeException("Servicio no encontrado")
            );

        // Comprobar reserva en el mismo horario
        boolean occupied = appointmentRepository
            .existsByStylistIdAndDateAndStatusNot(
                stylist.getId(),
                request.getDate(),
                AppointmentStatus.CANCELLED
            );

        if (occupied) {
            throw new RuntimeException(
                "El barbero ya tiene una reserva en ese horario"
            );
        }

        // Crear reserva
        Appointment appointment = Appointment.builder()
            .date(request.getDate())
            .status(AppointmentStatus.PENDING)
            .observations(request.getObservations())
            .service(service)
            .client(client)
            .stylist(stylist)
            .build();

        Appointment saved = appointmentRepository.save(appointment);

        return mapToResponse(saved);
    }


    // LISTAR TODAS LAS RESERVAS
    @Transactional(readOnly = true)
    public List<AppointmentResponse> findAll() {

        return appointmentRepository.findAll()
            .stream()
            .map(this::mapToResponse)
            .toList();
    }


    // BUSCAR RESERVA POR ID
    @Transactional(readOnly = true)
    public AppointmentResponse findById(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Reserva no encontrada")
            );

        return mapToResponse(appointment);
    }


    // LISTAR RESERVAS DEL CLIENTE
    @Transactional(readOnly = true)
    public List<AppointmentResponse> findByClient(Long clientId) {

        return appointmentRepository.findByClientId(clientId)
            .stream()
            .map(this::mapToResponse)
            .toList();
    }


    // LISTAR RESERVAS DEL BARBERO
    @Transactional(readOnly = true)
    public List<AppointmentResponse> findByStylist(Long stylistId) {

        return appointmentRepository.findByStylistId(stylistId)
            .stream()
            .map(this::mapToResponse)
            .toList();
    }


    // CAMBIAR ESTADO DE LA RESERVA
    @Transactional
    public AppointmentResponse updateStatus(
            Long id,
            AppointmentStatus status) {

        Appointment appointment = appointmentRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Reserva no encontrada")
            );

        appointment.setStatus(status);

        return mapToResponse(
            appointmentRepository.save(appointment)
        );
    }


    // CANCELAR RESERVA
    @Transactional
    public void cancel(Long id, String username) {

        Appointment appointment = appointmentRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Reserva no encontrada")
            );

        if (!appointment.getClient().getUsername().equals(username)) {
            throw new RuntimeException(
                "No puedes cancelar una reserva que no te pertenece"
            );
        }

        if (appointment.getStatus() == AppointmentStatus.COMPLETED) {
            throw new RuntimeException(
                "No puedes cancelar una cita completada"
            );
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);

        appointmentRepository.save(appointment);
    }


    // CONVERTIR ENTITY A DTO
    private AppointmentResponse mapToResponse(
            Appointment appointment) {

        return AppointmentResponse.builder()
            .id(appointment.getId())
            .date(appointment.getDate())
            .status(appointment.getStatus())
            .observations(appointment.getObservations())
            .serviceId(appointment.getService().getId())
            .clientId(appointment.getClient().getId())
            .clientName(appointment.getClient().getPerson().getName())
            .stylistId(appointment.getStylist().getId())
            .stylistName(appointment.getStylist().getPerson().getName())
            .createdAt(appointment.getCreatedAt())
            .updatedAt(appointment.getUpdatedAt())
            .build();
    }
}