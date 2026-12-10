package org.cr.soap_service.interfaces;

import org.cr.soap_service.types.PolicyRequest;

import java.math.BigDecimal;

public interface PremiumCalculation {
    BigDecimal calculate(PolicyRequest request);
}
