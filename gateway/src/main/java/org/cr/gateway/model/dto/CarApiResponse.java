package org.cr.gateway.model.dto;

import java.math.BigDecimal;

public record CarApiResponse(
        Long id,
        String brand,
        String imageUrl,
        String model,
        BigDecimal price
) {
}
