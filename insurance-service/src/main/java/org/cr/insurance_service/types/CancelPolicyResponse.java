package org.cr.insurance_service.types;

public record CancelPolicyResponse(
         String externalReference,
         String policyNumber,
         PolicyStatus policyStatus
) {
}
