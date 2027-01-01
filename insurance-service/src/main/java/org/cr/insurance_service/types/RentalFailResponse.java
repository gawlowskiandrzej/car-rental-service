package org.cr.insurance_service.types;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RentalFailResponse extends RentalResponse{
    private String message;

    public RentalFailResponse(String externalReference, InsuranceStatus status, String message) {
        super(externalReference, "insurance", status);
        this.message = message;
    }
}
