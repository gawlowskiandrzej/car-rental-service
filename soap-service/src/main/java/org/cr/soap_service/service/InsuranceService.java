package org.cr.soap_service.service;

import jakarta.jws.WebService;
import org.cr.soap_service.types.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@WebService
@Service
public class InsuranceService {

    private static final Logger log = LoggerFactory.getLogger(InsuranceService.class);
    private final PolicyService policyService;

    public InsuranceService(PolicyService policyService) {
        this.policyService = policyService;
    }

    public InsurancePremium calculatePremium(CalculatePremiumRequest request) throws FaultInfo {
        log.info("calculate premium ref={}", request != null ? request.getExternalReference() : null);

        return policyService.quote(request);
    }
}
