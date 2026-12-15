package org.cr.insurance_service.models;

import lombok.extern.slf4j.Slf4j;
import org.cr.insurance_service.types.*;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;

@Component
@Slf4j
public class InsuranceMessageListener {
    private final InsuranceSoapClient insuranceSoapClient;

    public InsuranceMessageListener(InsuranceSoapClient insuranceSoapClient) {
        this.insuranceSoapClient = insuranceSoapClient;
    }

    @RabbitListener(queues = RabbitConfig.ISSUE_QUEUE)
    public void makeInsurance(PolicyRequest request) {
        try {
            //        final LocalDate today = LocalDate.now();
//
//        final PolicyRequest request = new PolicyRequest(
//                "1232",
//                new Driver(
//                        "123123",
//                        toXmlCalendar(today.minusYears(5)),
//                        toXmlCalendar(today.plusYears(4)),
//                        toXmlCalendar(today.minusYears(34))
//                ),
//                CarType.ECONOMY,
//                toXmlCalendar(today),
//                toXmlCalendar(today.plusYears(1).minusDays(1))
//        );
            PolicyResponse response = insuranceSoapClient.issuePolicy(request);
            log.info("Policy issued: {}", response);

        } catch (Exception e) {
            log.error("Policy rejected: {}, {}", e.getMessage(), e.getStackTrace());
        }
    }

    @RabbitListener(queues = RabbitConfig.CANCEL_QUEUE)
    public void cancelPolicy(CancelPolicyRequest request) {
        try {
            insuranceSoapClient.cancelPolicy(request);
            log.info("Policy cancelled: {}", request);

        } catch (FaultInfo e) {
            log.error("Cancel rejected: {}", e.getMessage());
        }
    }

    private static XMLGregorianCalendar toXmlCalendar(LocalDate date) throws DatatypeConfigurationException {
        return DatatypeFactory.newInstance()
                .newXMLGregorianCalendar(date.toString());
    }
}
