package org.cr.soap_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class CancelPolicyResponse {
    private String externalReference;
    private String policyNumber;
    private PolicyStatus policyStatus;
}
