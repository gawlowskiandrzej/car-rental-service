package org.cr.gateway.model;

import org.cr.gateway.model.dto.RentalInput;
import org.cr.gateway.model.dto.RentalRequest;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class RentalMapper {
    public RentalRequest toRequest(RentalInput input, UUID externalReference, Long carId, CarType carType){
        return new RentalRequest(
                externalReference.toString(),
                input.driver(),
                carId,
                carType,
                input.startDate(),
                input.endDate()
        );
    }
}
