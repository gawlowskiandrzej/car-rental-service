package org.cr.rental_service.models.dto;

import java.math.BigDecimal;

public record CarResponse(
        String brand,
        String imageUrl,
        String model,
        BigDecimal price
) {
}
