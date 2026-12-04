package com.barber.backend.serviceItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Table (name = "service_items")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class ServiceItem {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Descripción del servicio
    @Column(columnDefinition = "TEXT")
    private String description;

    // Precio del servicio
    @DecimalMin (value = "0.00", message = "El precio no puede ser negativo")
    @Column (nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Duración del servicio en minutos
    @Min (value = 1, message = "La duración debe ser mayor a cero")
    @Column(nullable = false)
    private Integer durationMinutes;

    // Estado del servicio
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    // Imagen 
    @Column(length = 500)
    private String imageUrl;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}