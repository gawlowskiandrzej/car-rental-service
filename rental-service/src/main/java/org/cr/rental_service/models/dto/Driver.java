package org.cr.rental_service.models.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;

public record Driver(
        String licenseNumber,
        XMLGregorianCalendar licenseIssueDate,
        XMLGregorianCalendar licenseExpireDate,
        XMLGregorianCalendar birthDate
) {

}
