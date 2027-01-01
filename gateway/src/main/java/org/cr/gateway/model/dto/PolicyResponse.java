package org.cr.gateway.model.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Locale;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class PolicyResponse extends org.cr.gateway.model.dto.RentalResponse {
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
