package org.cr.insurance_service.models;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.cr.insurance_service.repository.InsuranceRepository;
import org.cr.insurance_service.service.InsuranceService;
import org.cr.insurance_service.types.*;
import org.jspecify.annotations.NonNull;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@Slf4j
@RequiredArgsConstructor
public class InsuranceMessageListener {
    private final InsuranceSoapClient insuranceSoapClient;
    private final RabbitTemplate rabbitTemplate;
    private final InsuranceService service;

    @RabbitListener(queues = RabbitConfig.INSURANCE_REQUEST)
    public void makeInsurance(RentalRequest request) throws DatatypeConfigurationException {
        try {

            PolicyResponse response = insuranceSoapClient.issuePolicy(request);

            response.setStatus(InsuranceStatus.CONFIRMED);

            log.info("Policy issued: {}", response);
            service.save(response);
            rabbitTemplate.convertAndSend(RabbitConfig.TOPIC,RabbitConfig.INSURANCE_CONFIRMED, response);

        } catch (Exception e) {
            log.error("Policy rejected: {}, {}", e.getMessage(), e.getStackTrace());

            final RentalFailResponse rentalFailResponse = new RentalFailResponse(
                    request.getExternalReference(),
                    InsuranceStatus.CANCELLED,
                    e.getMessage()
            );
            rabbitTemplate.convertAndSend(RabbitConfig.TOPIC,RabbitConfig.INSURANCE_REJECTED, rentalFailResponse);
            // Send to cancel_queue for compensation
            final PolicyResponse policyResponse = createCancellPolicyResponse(request.getExternalReference());
            service.save(policyResponse);

        }
    }

    @RabbitListener(queues = RabbitConfig.INSURANCE_COMPENSATION)
    public void cancelPolicy(RentalFailResponse request) {
        if (request.getServiceName().equals(RabbitConfig.SERVICE_NAME)) return;
        try {
            insuranceSoapClient.cancelPolicy(new CancelPolicyRequest(request.getExternalReference()));
            log.info("Policy cancelled: {}", request);
            final PolicyResponse policyResponse = createCancellPolicyResponse(request.getExternalReference());
            service.save(policyResponse);

        } catch (FaultInfo e) {
            log.error("Cancel rejected: {}", e.getMessage());
            throw new RuntimeException(e);
        } catch (DatatypeConfigurationException e) {
            log.error("Unexpected exception: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private static XMLGregorianCalendar toXmlCalendar(LocalDate date) throws DatatypeConfigurationException {
        return DatatypeFactory.newInstance()
                .newXMLGregorianCalendar(date.toString());
    }

    private static @NonNull PolicyResponse createCancellPolicyResponse(String externalReference) throws DatatypeConfigurationException {
        return new PolicyResponse(
                externalReference,
                PolicyStatus.CANCELLED,
                InsuranceStatus.CANCELLED,
                DatatypeFactory.newInstance().newXMLGregorianCalendar(LocalDateTime.now().toString())
        );
    }
}
