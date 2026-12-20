package org.cr.rental_service.models.dto;

import jakarta.persistence.*;
import org.cr.rental_service.models.RentalStatus;
import org.cr.rental_service.models.entity.Car;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record RentalResponse(
        Car car,
        OffsetDateTime startDate,
        OffsetDateTime endDate,
        BigDecimal totalPrice,
        RentalStatus rentalStatus,
        String insurancePolicyNumber
) {

}
