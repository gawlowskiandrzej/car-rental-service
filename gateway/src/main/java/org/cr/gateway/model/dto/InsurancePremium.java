package org.cr.gateway.model.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.cr.gateway.model.CurrencyAdapter;

import java.math.BigDecimal;
import java.util.Currency;

@Setter
@Getter
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class InsurancePremium {

    BigDecimal premium;

    @XmlJavaTypeAdapter(CurrencyAdapter.class)
    Currency currency;
}
