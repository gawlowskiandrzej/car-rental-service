package org.cr.insurance_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RentalRequest {

    private String externalReference;
    private Driver driver;
    private Long carId;
    private CarType carType;
    private XMLGregorianCalendar startDate;
    private XMLGregorianCalendar endDate;

}
