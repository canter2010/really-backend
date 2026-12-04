package com.barber.backend.serviceItem;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth/services")
@RequiredArgsConstructor
public class ServiceItemController {

    private final ServiceItemService serviceItemService;

    // Crear servicio
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceItemResponse create(
            @Valid @RequestBody ServiceItemRequest request
    ) {

        return serviceItemService.create(request);
    }

    // Listar todos
    @GetMapping
    public List<ServiceItem> findAll() {

        return serviceItemService.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ServiceItem findById(
            @PathVariable Long id
    ) {

        return serviceItemService.findById(id);
    }

    // Listar servicios activos
    @GetMapping("/active")
    public List<ServiceItem> findActive() {

        return serviceItemService.findActive();
    }

    // Filtrar por estado
    @GetMapping("/filter")
    public List<ServiceItem> findByActive(
            @RequestParam Boolean active
    ) {

        return serviceItemService.findByActive(active);
    }

    // Buscar por nombre
    @GetMapping("/search")
    public List<ServiceItem> search(
            @RequestParam String name
    ) {

        return serviceItemService.searchByName(name);
    }

    // Actualizar servicio
    @PutMapping("/{id}")
    public ServiceItem update(
            @PathVariable Long id,
            @Valid @RequestBody ServiceItem serviceItem
    ) {

        return serviceItemService.update(id, serviceItem);
    }

    // Activar o desactivar
    @PatchMapping("/{id}/active")
    public ServiceItem updateActive(
            @PathVariable Long id,
            @RequestParam Boolean active
    ) {

        return serviceItemService.updateActive(id, active);
    }

    // Eliminar servicio
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long id
    ) {

        serviceItemService.delete(id);
    }

}