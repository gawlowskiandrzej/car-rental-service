package org.cr.soap_service.interfaces;

import org.cr.soap_service.types.CalculatePremiumRequest;
import org.cr.soap_service.types.CarType;

import java.math.BigDecimal;

public interface PremiumCalculation {
    BigDecimal calculate(CalculatePremiumRequest request);
}
