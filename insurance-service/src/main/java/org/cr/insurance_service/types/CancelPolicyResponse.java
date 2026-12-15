package org.cr.insurance_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CancelPolicyResponse {
    private String externalReference;
    private String policyNumber;
    private PolicyStatus policyStatus;


    @Override
    public String toString() {
        return "CancelPolicyResponse{" +
                "externalReference='" + externalReference + '\'' +
                ", policyNumber='" + policyNumber + '\'' +
                ", policyStatus=" + policyStatus +
                '}';
    }
}
