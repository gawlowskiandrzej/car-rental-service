package org.cr.rental_service.models.dto;

import java.math.BigDecimal;

public record CarApiResponse(
        Long id,
        String brand,
        String imageUrl,
        String model,
        BigDecimal price
) {
}
