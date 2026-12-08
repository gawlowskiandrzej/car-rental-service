package org.cr.soap_service.service;

import org.cr.soap_service.interfaces.PremiumCalculation;
import org.cr.soap_service.models.PolicyValidator;
import org.cr.soap_service.types.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Locale;

@Service
public class PolicyService {

    private final PremiumCalculation premiumCalculation;
    private final PolicyValidator policyValidator;

    public PolicyService(PremiumCalculation premiumCalculation, PolicyValidator policyValidator) {
        this.premiumCalculation = premiumCalculation;
        this.policyValidator = policyValidator;
    }

    public InsurancePremium quote(CalculatePremiumRequest request) throws FaultInfo {
        policyValidator.validatePayload(request);
        BigDecimal premium = premiumCalculation.calculate(request);
        return new InsurancePremium(premium, Currency.getInstance(Locale.US));
    }
}
