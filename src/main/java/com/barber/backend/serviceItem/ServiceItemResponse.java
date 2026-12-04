package com.barber.backend.serviceItem;

public record ServiceItemResponse(
        ServiceItem serviceItem,
        String message
) {
}
