package org.cr.gateway.service;

import lombok.RequiredArgsConstructor;
import org.cr.gateway.model.dto.CarResponse;
import org.cr.gateway.model.dto.PolicyResponse;
import org.cr.gateway.model.dto.RentalFailResponse;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RabbitReceiveHandler {
    private final CarRentalService service;

    @RabbitListener(queues = "gateway.car.confirmed")
    public void carConfirmed(CarResponse response){
        service.receiveResponse(response);
    }

    @RabbitListener(queues = "gateway.car.rejected")
    public void carRejected(RentalFailResponse response){
        service.receiveResponse(response);
    }

    @RabbitListener(queues = "gateway.insurance.confirmed")
    public void insuranceConfirmed(PolicyResponse response){
        service.receiveResponse(response);
    }

    @RabbitListener(queues = "gateway.insurance.rejected")
    public void insuranceRejected(RentalFailResponse response){
        service.receiveResponse(response);
    }

}
