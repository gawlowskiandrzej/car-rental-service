package org.cr.rental_service.models;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.cr.rental_service.models.dto.InsuranceStatus;
import org.cr.rental_service.models.dto.RentalResponse;

@EqualsAndHashCode(callSuper = true)
@Data
public class RentalFailResponse extends RentalResponse {
    private String message;

    public RentalFailResponse(String externalReference, InsuranceStatus status, String message) {
        super(externalReference, "rental", status);
        this.message = message;
    }
}
