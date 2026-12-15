package org.cr.insurance_service.types;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.cr.insurance_service.models.CurrencyAdapter;

import java.math.BigDecimal;
import java.util.Currency;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class InsurancePremium {

    BigDecimal premium;

    @XmlJavaTypeAdapter(CurrencyAdapter.class)
    Currency currency;

    @Override
    public String toString() {
        return "InsurancePremium{" +
                "premium=" + premium +
                ", currency=" + currency +
                '}';
    }
}
