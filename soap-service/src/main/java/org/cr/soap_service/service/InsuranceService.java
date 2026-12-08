package org.cr.soap_service.service;

import jakarta.jws.WebService;
import lombok.extern.slf4j.Slf4j;
import org.cr.soap_service.types.*;
import org.springframework.stereotype.Service;

@Slf4j
@WebService
@Service
public class InsuranceService {

    private final PolicyService policyService;

    public InsuranceService(PolicyService policyService) {
        this.policyService = policyService;
    }

    public InsurancePremium calculatePremium(CalculatePremiumRequest request) throws FaultInfo {
        log.info("calculate premium ref={}", request != null ? request.getExternalReference() : null);

        return policyService.quote(request);
    }
}
