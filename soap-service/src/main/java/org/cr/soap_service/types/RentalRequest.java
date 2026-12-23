package org.cr.soap_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.cr.soap_service.models.Helper;

import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;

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

    public BigDecimal duration(){
        return Helper.diffTwoDates(
                startDate.toGregorianCalendar().toZonedDateTime().toLocalDate(),
                endDate.toGregorianCalendar().toZonedDateTime().toLocalDate()
        );
    }

}
