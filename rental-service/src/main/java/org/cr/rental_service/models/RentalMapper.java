package org.cr.rental_service.models;

import org.cr.rental_service.models.dto.CarRequest;
import org.cr.rental_service.models.dto.RentalRequest;
import org.cr.rental_service.models.dto.RentalResponse;
import org.cr.rental_service.models.entity.Car;
import org.cr.rental_service.models.entity.Rental;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Component
public class RentalMapper {
//    public Rental toRental(RentalRequest rentalRequest, CarRequest carRequest) {
//        return Rental
//                .builder()
//                .car(
//                        Car
//                                .builder()
//                                .id(rentalRequest.carId())
//                                .build()
//                )
//                .startDate(OffsetDateTime.from(rentalRequest.startDate()))
//                .endDate(OffsetDateTime.from(rentalRequest.endDate()))
//                .totalPrice(new BigDecimal(0))
//                .rentalStatus(rentalRequest).insurancePolicyNumber().build()
//    }
//    public RentalResponse toResponse(Rental rental){
//        return new RentalResponse(
//                rental.getCar(),
//                rental.getStartDate(),
//                rental.getEndDate(),
//                rental.getTotalPrice(),
//                rental.getRentalStatus(),
//                rental.getInsurancePolicyNumber()
//        );
//    }
}
