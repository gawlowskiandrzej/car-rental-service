package org.cr.insurance_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PolicyResponse {
    String externalReference;
    String policyNumber;
    PolicyStatus policyStatus;
    InsurancePremium insurancePremium;
    XMLGregorianCalendar issuedAt;

    @Override
    public String toString() {
        return "PolicyResponse{" +
                "externalReference='" + externalReference + '\'' +
                ", policyNumber='" + policyNumber + '\'' +
                ", policyStatus=" + policyStatus +
                ", insurancePremium=" + insurancePremium +
                ", issuedAt=" + issuedAt +
                '}';
    }
}
