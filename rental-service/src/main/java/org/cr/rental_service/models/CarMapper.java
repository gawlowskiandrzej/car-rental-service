package org.cr.rental_service.models;

import org.cr.rental_service.models.dto.CarResponse;
import org.cr.rental_service.models.entity.Car;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {
    public CarResponse toResponse(Car car) {
        return new CarResponse(
                car.getBrand(),
                car.getImageUrl(),
                car.getModel(),
                car.getIsCarReserved(),
                car.getPrice()
        );
    }
}
