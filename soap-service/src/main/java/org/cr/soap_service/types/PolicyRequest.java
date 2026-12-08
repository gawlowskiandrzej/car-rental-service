package org.cr.soap_service.types;

import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;

@Getter
@Setter
public class PolicyRequest {
    String externalReference;
    Driver driver;
    CarTypes cartType;
    InsurancePremium insurancePremium;

    XMLGregorianCalendar startDate;
    XMLGregorianCalendar endDate;

}
