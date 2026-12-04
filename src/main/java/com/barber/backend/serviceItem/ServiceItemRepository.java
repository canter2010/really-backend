package com.barber.backend.serviceItem;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ServiceItemRepository extends JpaRepository<ServiceItem, Long> {

    List<ServiceItem> findByNameContainingIgnoreCase(String name);

    List<ServiceItem> findByActiveTrue();

    List<ServiceItem> findByActive(Boolean active);

    boolean existsByNameIgnoreCase(String name);

    Optional<ServiceItem> findByNameIgnoreCase(String name);

}
