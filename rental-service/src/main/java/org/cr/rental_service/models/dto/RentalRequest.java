package org.cr.rental_service.models.dto;

import java.time.LocalDateTime;

public record RentalRequest(
        long carId,
        DriverRequest driverData,
        LocalDateTime startDate,
        LocalDateTime endDate
) {
}
