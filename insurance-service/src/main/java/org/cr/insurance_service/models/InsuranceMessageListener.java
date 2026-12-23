package org.cr.insurance_service.models;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.cr.insurance_service.types.*;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;

@Component
@Slf4j
@RequiredArgsConstructor
public class InsuranceMessageListener {
    private final InsuranceSoapClient insuranceSoapClient;
    private final RabbitTemplate rabbitTemplate;

    @Transactional
    @RabbitListener(queues = RabbitConfig.ISSUE_QUEUE)
    public void makeInsurance(RentalRequest request) {
        try {

            PolicyResponse response = insuranceSoapClient.issuePolicy(request);

            final RentalResponse rentalResponse = new RentalResponse(
                    request.getExternalReference(),
                    RabbitConfig.SERVICE_NAME,
                    RentalStatus.CONFIRMED
            );

            log.info("Policy issued: {}", rentalResponse);
            rabbitTemplate.convertAndSend(RabbitConfig.RESULT_QUEUE, rentalResponse);

        } catch (Exception e) {
            log.error("Policy rejected: {}, {}", e.getMessage(), e.getStackTrace());

            final RentalResponse rentalResponse = new RentalResponse(
                    request.getExternalReference(),
                    RabbitConfig.SERVICE_NAME,
                    RentalStatus.CANCELLED
            );
            rabbitTemplate.convertAndSend(RabbitConfig.RESULT_QUEUE, rentalResponse);
            // Send to cancel_queue for compensation
            rabbitTemplate.convertAndSend(RabbitConfig.FAIL_QUEUE, new ExceptionResponse(
                    request.getExternalReference(), RabbitConfig.SERVICE_NAME, request.getCarId(), e.getMessage()
            ));
        }
    }

    @Transactional
    @RabbitListener(queues = RabbitConfig.FAIL_QUEUE)
    public void cancelPolicy(ExceptionResponse request) {
        if (request.failedService().equals(RabbitConfig.SERVICE_NAME)) return;
        try {

            insuranceSoapClient.cancelPolicy(new CancelPolicyRequest(request.externalReference()));
            log.info("Policy cancelled: {}", request);

        } catch (FaultInfo e) {
            log.error("Cancel rejected: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private static XMLGregorianCalendar toXmlCalendar(LocalDate date) throws DatatypeConfigurationException {
        return DatatypeFactory.newInstance()
                .newXMLGregorianCalendar(date.toString());
    }
}
