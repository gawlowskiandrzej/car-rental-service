package org.cr.insurance_service.types;

public record ExceptionResponse(
        String externalReference,
        String failedService,
        Long carId,
        String message
) {
}
