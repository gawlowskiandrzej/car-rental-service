package org.cr.insurance_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PolicyRequest {

    private String externalReference;
    private Driver driver;
    private CarType carType;
    private XMLGregorianCalendar startDate;
    private XMLGregorianCalendar endDate;

}
