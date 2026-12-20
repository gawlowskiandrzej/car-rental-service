package org.cr.rental_service.models.dto;

import java.time.LocalDateTime;

public record DriverRequest(
        String name,
        String surname,
        LocalDateTime licenceIssueDate,
        LocalDateTime licenceExpireDate,
        LocalDateTime birthDate
) {
}
