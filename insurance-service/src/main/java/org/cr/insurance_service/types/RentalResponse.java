package org.cr.insurance_service.types;

public record RentalResponse(
        String externalReference,
        String serviceName,
        RentalStatus status
) {

}
