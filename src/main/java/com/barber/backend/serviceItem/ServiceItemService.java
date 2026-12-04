package com.barber.backend.serviceItem;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ServiceItemService {

    private final ServiceItemRepository serviceItemRepository;

    public ServiceItemResponse create(ServiceItemRequest request) {

        String validation = validateServiceItem(request);
        if (!validation.isEmpty()) {
            return new ServiceItemResponse(null, validation);
        }

        if (serviceItemRepository.existsByNameIgnoreCase(
                request.getName())) {

            return new ServiceItemResponse(
                    null,
                    "Ya existe un servicio con ese nombre"
            );
        }

        ServiceItem serviceItem = ServiceItem.builder()
                .name(request.getName())
                .active(request.getActive())
                .description(request.getDescription())
                .price(request.getPrice())
                .durationMinutes(request.getDurationMinutes())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        ServiceItem savedService = serviceItemRepository.save(serviceItem);

        System.out.println("Servicio creado exitosamente");

        return new ServiceItemResponse(
                savedService,
                "Servicio creado exitosamente"
        );
    }

    @Transactional(readOnly = true)
    public List<ServiceItem> findAll() {

        return serviceItemRepository.findAll();
    }

    @Transactional(readOnly = true)
    public ServiceItem findById(Long id) {

        return serviceItemRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Servicio no encontrado con ID: " + id
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<ServiceItem> findActive() {

        return serviceItemRepository.findByActiveTrue();
    }

    @Transactional(readOnly = true)
    public List<ServiceItem> findByActive(Boolean active) {

        return serviceItemRepository.findByActive(active);
    }

    @Transactional(readOnly = true)
    public List<ServiceItem> searchByName(String name) {

        return serviceItemRepository
                .findByNameContainingIgnoreCase(name);
    }

    public ServiceItem update(
            Long id,
            ServiceItem serviceItemRequest
    ) {

        ServiceItem serviceItem = findById(id);

        //validateServiceItem(serviceItemRequest);

        if (!serviceItem.getName().equalsIgnoreCase(
                serviceItemRequest.getName())
                && serviceItemRepository.existsByNameIgnoreCase(
                        serviceItemRequest.getName())) {

            throw new RuntimeException(
                    "Ya existe otro servicio con ese nombre"
            );
        }

        serviceItem.setName(serviceItemRequest.getName());
        serviceItem.setDescription(
                serviceItemRequest.getDescription()
        );
        serviceItem.setPrice(serviceItemRequest.getPrice());
        serviceItem.setDurationMinutes(
                serviceItemRequest.getDurationMinutes()
        );
        serviceItem.setActive(serviceItemRequest.getActive());
        serviceItem.setImageUrl(
                serviceItemRequest.getImageUrl()
        );

        return serviceItemRepository.save(serviceItem);
    }

    public ServiceItem updateActive(
            Long id,
            Boolean active
    ) {

        ServiceItem serviceItem = findById(id);

        serviceItem.setActive(active);

        return serviceItemRepository.save(serviceItem);
    }

    public void delete(Long id) {

        ServiceItem serviceItem = findById(id);

        serviceItemRepository.delete(serviceItem);
    }

    private String validateServiceItem(ServiceItemRequest serviceItem) {

        String res = "";
        if (serviceItem.getPrice() == null) {
            res = "El precio esObligatorio";
        }

        if (serviceItem.getPrice().signum() < 0) {
            res = "El precio no puede ser negativo";
        }

        if (serviceItem.getDurationMinutes() == null
                || serviceItem.getDurationMinutes() <= 0) {
            res = "La duración debe ser mayor a cero";

        }

        return  res;

    }

}