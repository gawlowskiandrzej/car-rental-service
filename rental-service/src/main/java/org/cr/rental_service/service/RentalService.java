package org.cr.rental_service.service;

import lombok.RequiredArgsConstructor;
import org.cr.rental_service.models.dto.RentalRequest;
import org.cr.rental_service.models.entity.Car;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class RentalService {
    private final CarService carService;


//    public List<RentalResponse> getRentals() {
//        return repository.findAll()
//                .stream()
//                .map(mapper::toResponse)
//                .toList();
//    }
//    public RentalResponse getRentalById(long id) {
//        return repository.findById(id)
//                .map(mapper::toResponse)
//                .orElseThrow(IllegalArgumentException::new);
//    }
    public void saveRental(RentalRequest request){
        //repository.save(mapper.)
    }
    public Car reserveCar(Long carId, UUID uuid) throws RuntimeException{
        return carService.reserveCar(carId, uuid);
    }
    public void unReserveCar(UUID uuid){
        carService.unReserveCar(uuid);
    }
}
