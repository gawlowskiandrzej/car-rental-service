package org.cr.soap_service.service;

import org.cr.soap_service.interfaces.PremiumCalculation;
import org.cr.soap_service.types.CancelPolicyRequest;
import org.cr.soap_service.types.CancelPolicyResponse;
import org.cr.soap_service.models.PolicyValidator;
import org.cr.soap_service.types.*;
import org.springframework.stereotype.Service;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.time.Year;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PolicyService {

    private final PremiumCalculation premiumCalculation;
    private final PolicyValidator policyValidator;
    private final AtomicLong sequence = new AtomicLong();

    public PolicyService(PremiumCalculation premiumCalculation, PolicyValidator policyValidator) {
        this.premiumCalculation = premiumCalculation;
        this.policyValidator = policyValidator;
    }

    public PolicyResponse issue(PolicyRequest request) throws FaultInfo, DatatypeConfigurationException {
        policyValidator.validatePayload(request);

        String policyNumber = getPolicyNumber();
        InsurancePremium premium = quote(request);
        GregorianCalendar utc = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        XMLGregorianCalendar issuedAt = DatatypeFactory.newInstance().newXMLGregorianCalendar(utc);

        return new PolicyResponse(policyNumber, PolicyStatus.ISSUED, premium, issuedAt);
    }

    public CancelPolicyResponse cancel(CancelPolicyRequest request) throws FaultInfo {
        policyValidator.required(request);
        return new CancelPolicyResponse(request.getExternalReference(),getPolicyNumber() ,PolicyStatus.CANCELLED);
    }

    private String getPolicyNumber() {
        return "POL-%d-%06d".formatted(Year.now().getValue(), sequence.incrementAndGet());
    }

    private InsurancePremium quote(PolicyRequest request) throws FaultInfo {
        BigDecimal premium = premiumCalculation.calculate(request);
        return new InsurancePremium(premium, Currency.getInstance(Locale.US));
    }
}
