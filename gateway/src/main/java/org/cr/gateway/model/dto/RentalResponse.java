package org.cr.gateway.model.dto;


import org.cr.gateway.model.RentalStatus;

public record RentalResponse(
        String externalReference,
        String serviceName,
        RentalStatus status
) {

}
