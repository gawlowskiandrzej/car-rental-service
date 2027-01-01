package org.cr.rental_service.models.dto;

import org.cr.rental_service.models.RentalStatus;

public record ExceptionResponse(
        String externalReference,
        String failedService,
        Long carId,
        String message
) {
}
