package org.cr.rental_service.models.dto;

import jakarta.persistence.Column;
import org.cr.rental_service.models.CarType;

import java.math.BigDecimal;

public record CarRequest(
        String brand,
        String model,
        String imageUrl,
        BigDecimal price,
        CarType carType
) {
}
