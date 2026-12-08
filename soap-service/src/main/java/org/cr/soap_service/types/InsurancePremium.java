package org.cr.soap_service.types;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Currency;

@Setter
@Getter
@AllArgsConstructor
public class InsurancePremium {
    BigDecimal premium;
    Currency currency;
}
