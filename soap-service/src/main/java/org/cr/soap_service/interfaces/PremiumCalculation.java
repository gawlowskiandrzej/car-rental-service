package org.cr.soap_service.interfaces;

import org.cr.soap_service.types.RentalRequest;

import java.math.BigDecimal;

public interface PremiumCalculation {
    BigDecimal calculate(RentalRequest request);
}
