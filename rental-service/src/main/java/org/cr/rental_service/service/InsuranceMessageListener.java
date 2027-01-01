package org.cr.rental_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.cr.rental_service.models.CarMapper;
import org.cr.rental_service.models.RentalFailResponse;
import org.cr.rental_service.models.RentalStatus;
import org.cr.rental_service.models.dto.*;
import org.cr.rental_service.models.RabbitConfig;
import org.cr.rental_service.models.entity.Car;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class InsuranceMessageListener {
    private final RentalService rentalService;
    private final RabbitTemplate rabbitTemplate;
    private final CarMapper carMapper;

    @RabbitListener(queues = RabbitConfig.CAR_REQUEST)
    public void doRental(RentalRequest request) {
        try {
            final Car reserveCar = rentalService.reserveCar(request.carId(), UUID.fromString(request.externalReference()));

            log.info("Car {} has been reserved: {}", request.carId(), request);
            final CarResponse response = carMapper.toResponse(request, InsuranceStatus.CONFIRMED, reserveCar.getBrand(), reserveCar.getImageUrl(), reserveCar.getModel(), reserveCar.getIsCarReserved(), reserveCar.getPrice());

            rabbitTemplate.convertAndSend(RabbitConfig.TOPIC, RabbitConfig.CAR_CONFIRMED, response);

        } catch (Exception e) {

            log.info("Exception on car {} is {}", request.carId(), e.getMessage());

            final RentalFailResponse rentalFailResponse = new RentalFailResponse(
                    request.externalReference(),
                    InsuranceStatus.CANCELLED,
                    e.getMessage()
            );

            rabbitTemplate.convertAndSend(RabbitConfig.TOPIC,RabbitConfig.CAR_REJECTED, rentalFailResponse);

        }
    }

    @RabbitListener(queues = RabbitConfig.CAR_COMPENSATION)
    public void onCancel(RentalFailResponse request) {
        if (request.getServiceName().equals(RabbitConfig.SERVICE_NAME)) return;
        try {
            rentalService.unReserveCar(UUID.fromString(request.getExternalReference()));
            log.info("Car has been released: {}", request);

        } catch (Exception e) {
            log.error("Cancel rejected: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
