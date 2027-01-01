package org.cr.rental_service.models;

import org.cr.rental_service.models.dto.CarApiResponse;
import org.cr.rental_service.models.dto.CarResponse;
import org.cr.rental_service.models.dto.InsuranceStatus;
import org.cr.rental_service.models.dto.RentalRequest;
import org.cr.rental_service.models.entity.Car;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CarMapper {
    public CarResponse toResponse(Car car) {
        return new CarResponse(
                car.getBrand(),
                car.getImageUrl(),
                car.getModel(),
                car.getPrice()
        );
    }
    public CarResponse toResponse(RentalRequest request, InsuranceStatus status, String brand, String imageUrl, String model, Boolean isCarReserved, BigDecimal price){
        return new CarResponse(
                request.externalReference(),
                status,
                brand,
                imageUrl,
                model,
                price
        );
    }
    public CarApiResponse toApiResponse(Car car){
        return new CarApiResponse(
                car.getId(),
                car.getBrand(),
                car.getImageUrl(),
                car.getModel(),
                car.getPrice()
        );
    }

}
