package org.cr.gateway.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RentalAggregateResponse {

    private PolicyResponse policyResponse;
    private CarResponse carResponse;

}
