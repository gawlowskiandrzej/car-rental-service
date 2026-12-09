package org.cr.soap_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;

@Setter
@Getter
@AllArgsConstructor
public class PolicyResponse {
    String policyNumber;
    PolicyStatus policyStatus;
    InsurancePremium insurancePremium;

    XMLGregorianCalendar issuedAt;
}
