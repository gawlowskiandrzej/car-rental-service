package org.cr.insurance_service.types;

import lombok.*;

import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Locale;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class PolicyResponse extends RentalResponse {
    String policyNumber;
    PolicyStatus policyStatus;
    InsurancePremium insurancePremium;
    XMLGregorianCalendar issuedAt;

    public PolicyResponse(String externalReference,PolicyStatus policyStatus, InsuranceStatus insuranceStatus,XMLGregorianCalendar issuedAt) {
        super(externalReference,"insurance", insuranceStatus);
        this.policyStatus = policyStatus;
        this.issuedAt = issuedAt;
        this.insurancePremium = new InsurancePremium(new BigDecimal(0), Currency.getInstance(Locale.US));
        this.policyNumber = "";
    }
}
