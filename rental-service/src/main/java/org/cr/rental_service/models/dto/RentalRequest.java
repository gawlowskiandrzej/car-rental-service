package org.cr.rental_service.models.dto;

import org.cr.rental_service.models.CarType;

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
