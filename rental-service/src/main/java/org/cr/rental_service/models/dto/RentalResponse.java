package org.cr.rental_service.models.dto;

import org.cr.rental_service.models.RentalStatus;

public record RentalResponse(
        String externalReference,
        String serviceName,
        RentalStatus status
) {

}
