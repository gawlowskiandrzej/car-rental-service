package org.cr.gateway.model.dto;

import javax.xml.datatype.XMLGregorianCalendar;

public record RentalInput(
        Driver driver,
        XMLGregorianCalendar startDate,
        XMLGregorianCalendar endDate
) {
}
