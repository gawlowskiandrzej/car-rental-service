package org.cr.soap_service.types;

import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;

@Setter
@Getter
public class CalculatePremiumRequest {

    private String externalReference;
    private Driver driver;
    private CarTypes carType;
    private XMLGregorianCalendar startDate;
    private XMLGregorianCalendar endDate;

}
