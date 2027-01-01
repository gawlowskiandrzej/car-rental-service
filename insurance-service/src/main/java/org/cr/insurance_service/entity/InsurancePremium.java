package org.cr.insurance_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.java.Log;
import org.cr.insurance_service.models.CurrencyConverter;

import java.math.BigDecimal;
import java.util.Currency;

@Entity
@Table(name = "INSURANCE_PREMIUM")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class InsurancePremium {
    @Id
    @GeneratedValue
    @Column(name = "INSURANCE_PREMIUM_ID")
    private Long id;
    @Column(name = "PREMIUM")
    private BigDecimal premium;
    @Column(name = "CURRENCY")
    @Convert(converter = CurrencyConverter.class)
    private Currency currency;
}
