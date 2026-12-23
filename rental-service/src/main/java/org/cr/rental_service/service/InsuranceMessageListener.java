package org.cr.rental_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.cr.rental_service.models.PolicyStatus;
import org.cr.rental_service.models.RentalStatus;
import org.cr.rental_service.models.dto.ExceptionResponse;
import org.cr.rental_service.models.RabbitConfig;
import org.cr.rental_service.models.dto.RentalRequest;
import org.cr.rental_service.models.dto.RentalResponse;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Slf4j
public class InsuranceMessageListener {
    private final RentalService rentalService;
    private final RabbitTemplate rabbitTemplate;

    @Transactional
    @RabbitListener(queues = RabbitConfig.ISSUE_QUEUE)
    public void doRental(RentalRequest request) {
        try {
            rentalService.reserveCar(request.carId());

            log.info("Car {} has been reserved: {}", request.carId(), request);

            final RentalResponse rentalResponse = new RentalResponse(
                    request.externalReference(),
                    RabbitConfig.SERVICE_NAME,
                    RentalStatus.CONFIRMED
            );

            rabbitTemplate.convertAndSend(RabbitConfig.RESULT_QUEUE, rentalResponse);

        } catch (RuntimeException e) {

            log.info("Exception on car {} is {}", request.carId(), e.getMessage());

            rabbitTemplate.convertAndSend(RabbitConfig.RESULT_QUEUE, new RentalResponse(
                    request.externalReference(),
                    RabbitConfig.SERVICE_NAME,
                    RentalStatus.CANCELLED
            ));

            rabbitTemplate.convertAndSend(RabbitConfig.FAIL_QUEUE, new ExceptionResponse(
                    request.externalReference(), RabbitConfig.SERVICE_NAME, request.carId(), "Car is already reserved"
            ));
        } catch (Exception e) {

            log.error("Rental rejected: {}, {}", e.getMessage(), e.getStackTrace());
            final RentalResponse policyResponse = new RentalResponse(
                    request.externalReference(),
                    RabbitConfig.SERVICE_NAME,
                    RentalStatus.CANCELLED
            );
            rabbitTemplate.convertAndSend(RabbitConfig.RESULT_QUEUE, policyResponse);
            // Send to cancel_queue for compensation
            rabbitTemplate.convertAndSend(RabbitConfig.FAIL_QUEUE, new ExceptionResponse(
                    request.externalReference(), RabbitConfig.SERVICE_NAME, request.carId(), e.getMessage()
            ));
        }
    }

    @Transactional
    @RabbitListener(queues = RabbitConfig.FAIL_QUEUE)
    public void onCancel(ExceptionResponse request) {
        if (request.failedService().equals(RabbitConfig.SERVICE_NAME)) return;
        try {
            rentalService.unReserveCar(request.carId());
            log.info("Policy cancelled: {}", request);

        } catch (Exception e) {
            log.error("Cancel rejected: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
