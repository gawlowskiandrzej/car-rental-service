package org.cr.soap_service.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import lombok.extern.slf4j.Slf4j;
import org.cr.soap_service.types.CancelPolicyRequest;
import org.cr.soap_service.types.CancelPolicyResponse;
import org.cr.soap_service.types.*;
import org.springframework.stereotype.Service;

import javax.xml.datatype.DatatypeConfigurationException;

@Slf4j
@Service
public class InsuranceService {

    private final PolicyService policyService;

    public InsuranceService(PolicyService policyService) {
        this.policyService = policyService;
    }

    @WebMethod(operationName = "issue")
    public PolicyResponse issuePolicy(@WebParam(name = "request") PolicyRequest request) throws DatatypeConfigurationException, FaultInfo {
        log.info("issue policy ref={}", request != null ? request.getExternalReference() : null);

        return policyService.issue(request);
    }
    @WebMethod(operationName = "cancel")
    public CancelPolicyResponse cancelPolicy(@WebParam(name = "request") CancelPolicyRequest request) throws FaultInfo {
        log.info("cancel policy ref={}", request != null ? request.getExternalReference() : null);

        return policyService.cancel(request);
    }


}
