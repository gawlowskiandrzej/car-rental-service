package org.cr.gateway.model.dto;


import org.cr.gateway.model.CarType;

import javax.xml.datatype.XMLGregorianCalendar;

public record RentalRequest(
         String externalReference,
         Driver driver,
         Long carId,
         CarType carType,
         XMLGregorianCalendar startDate,
         XMLGregorianCalendar endDate
) {
}
