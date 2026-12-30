package org.cr.insurance_service.types;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RentalResponse {
    private String externalReference;
    private String serviceName;
    private InsuranceStatus status;

}
