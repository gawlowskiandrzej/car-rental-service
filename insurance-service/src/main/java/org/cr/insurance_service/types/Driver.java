package org.cr.insurance_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;
import java.time.Period;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Driver {
     String licenseNumber;
     XMLGregorianCalendar licenceIssueDate;
     XMLGregorianCalendar licenseExpireDate;
     XMLGregorianCalendar birthDate;
}
