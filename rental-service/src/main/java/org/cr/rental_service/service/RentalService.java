package org.cr.rental_service.service;

import lombok.RequiredArgsConstructor;
import org.cr.rental_service.models.RentalMapper;
import org.cr.rental_service.models.dto.RentalRequest;
import org.cr.rental_service.models.dto.RentalResponse;
import org.cr.rental_service.repository.RentalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalService {
    private final RentalRepository repository;
    private final CarService carService;
    private final RentalMapper mapper;


    public List<RentalResponse> getRentals() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
    public RentalResponse getRentalById(long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(IllegalArgumentException::new);
    }
    public void saveRental(RentalRequest request){
        //repository.save(mapper.)
    }
    public void reserveCar(Long carId) throws RuntimeException{
        carService.reserveCar(carId);
    }
    public void unReserveCar(Long carId){
        carService.unReserveCar(carId);
    }
}
