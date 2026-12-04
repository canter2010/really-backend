package com.barber.backend.serviceItem;

import lombok.Getter;
import lombok.Setter;

import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Getter
@Setter
public class ServiceItemRequest {

    private String name;
    private String description;
    private BigDecimal price;
    private Integer durationMinutes;
    private Boolean active = true;
    private MultipartFile image;

}