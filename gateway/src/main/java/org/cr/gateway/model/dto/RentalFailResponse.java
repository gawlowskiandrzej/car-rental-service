package org.cr.gateway.model.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class RentalFailResponse extends org.cr.gateway.model.dto.RentalResponse {
    private String message;

    public RentalFailResponse(String externalReference, InsuranceStatus status, String message) {
        super(externalReference, "insurance", status);
        this.message = message;
    }
}
