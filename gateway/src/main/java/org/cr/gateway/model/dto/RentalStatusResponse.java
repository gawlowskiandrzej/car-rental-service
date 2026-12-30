package org.cr.gateway.model.dto;

import org.cr.gateway.model.RentalStatus;

import java.util.List;
import java.util.UUID;

public record RentalStatusResponse(
        UUID uuid,
        RentalStatus status,
        List<RentalResponse> responses
) {
}
