package org.cr.soap_service.types;

import lombok.Getter;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;
import java.time.Period;

@Getter
@Setter
public class Driver {
     String licenseNumber;
     XMLGregorianCalendar licenceIssueDate;
     XMLGregorianCalendar licenseExpireDate;
     XMLGregorianCalendar birthDate;

     public Integer driverAge(LocalDate start){
         return Period.between(
                 birthDate.toGregorianCalendar().toZonedDateTime().toLocalDate(), start)
                 .getYears();
     }
    public int licenseYears() {
        return Period.between(
                licenceIssueDate.toGregorianCalendar().toZonedDateTime().toLocalDate(),
                licenseExpireDate.toGregorianCalendar().toZonedDateTime().toLocalDate())
                .getYears();
    }
}
