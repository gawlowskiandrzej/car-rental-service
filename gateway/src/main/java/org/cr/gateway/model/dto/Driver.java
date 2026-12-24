package org.cr.gateway.model.dto;

import javax.xml.datatype.XMLGregorianCalendar;

public record Driver(
        String licenseNumber,
        XMLGregorianCalendar licenseIssueDate,
        XMLGregorianCalendar licenseExpireDate,
        XMLGregorianCalendar birthDate
) {

}
