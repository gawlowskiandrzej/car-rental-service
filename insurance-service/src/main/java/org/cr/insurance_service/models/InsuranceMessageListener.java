package org.cr.insurance_service.models;

import org.cr.insurance_service.types.*;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;

@RestController
@RequestMapping(value = "/insurance")
public class InsuranceMessageListener {
    private final InsuranceSoapClient insuranceSoapClient;

    public InsuranceMessageListener(InsuranceSoapClient insuranceSoapClient) {
        this.insuranceSoapClient = insuranceSoapClient;
    }

    @GetMapping
    public Object makeInsurance() throws DatatypeConfigurationException, FaultInfo {
        final LocalDate today = LocalDate.now();

        final PolicyRequest request = new PolicyRequest(
                "1232",
                new Driver(
                        "123123",
                        toXmlCalendar(today.minusYears(5)),
                        toXmlCalendar(today.plusYears(4)),
                        toXmlCalendar(today.minusYears(34))
                ),
                CarType.ECONOMY,
                toXmlCalendar(today),
                toXmlCalendar(today.plusYears(1).minusDays(1))
        );
        try {
            final PolicyResponse policyResponse = insuranceSoapClient.issuePolicy(request);
            return policyResponse;
        } catch (FaultInfo e){
            return e.getMessage();
        }
    }

    private static XMLGregorianCalendar toXmlCalendar(LocalDate date) throws DatatypeConfigurationException {
        return DatatypeFactory.newInstance()
                .newXMLGregorianCalendar(date.toString());
    }
}
