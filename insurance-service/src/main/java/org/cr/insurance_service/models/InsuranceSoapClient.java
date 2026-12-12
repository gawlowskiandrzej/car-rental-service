package org.cr.insurance_service.models;

import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;
import org.cr.insurance_service.interfaces.Insurable;
import org.cr.insurance_service.types.*;
import org.springframework.stereotype.Component;

import javax.xml.datatype.DatatypeConfigurationException;

@Component
public class InsuranceSoapClient {

    private final String SERVICE_NAME = "localhost";
    private final String ENDPOINT = "http://%s:8081/soap-api/service/insurance".formatted(SERVICE_NAME);
    private final Insurable insuranceService;


    public InsuranceSoapClient() {
        final JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(Insurable.class);

        factory.setAddress(ENDPOINT);
        this.insuranceService = (Insurable) factory.create();

    }

    public PolicyResponse issuePolicy(PolicyRequest request) throws DatatypeConfigurationException, FaultInfo{
        return insuranceService.issuePolicy(request);
    }

    public CancelPolicyResponse cancelPolicy(CancelPolicyRequest request) throws FaultInfo{
        return insuranceService.cancelPolicy(request);
    }
}
