package org.cr.soap_service.types;

import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;

public class Driver {
    public String licenseNumber;
    public XMLGregorianCalendar licenceIssueDate;
    public XMLGregorianCalendar licenseExpireDate;
    public XMLGregorianCalendar birthDate;
}
