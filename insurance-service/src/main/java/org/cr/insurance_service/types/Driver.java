package org.cr.insurance_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Driver {
     String licenseNumber;
     XMLGregorianCalendar licenseIssueDate;
     XMLGregorianCalendar licenseExpireDate;
     XMLGregorianCalendar birthDate;
}
