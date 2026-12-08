package org.cr.soap_service.types;

import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDateTime;

@Setter
@Getter
public class PolicyInfo {
    String policyNumber;
    PolicyStatus policyStatus;
    InsurancePremium insurancePremium;

    XMLGregorianCalendar issuedAt;
}
