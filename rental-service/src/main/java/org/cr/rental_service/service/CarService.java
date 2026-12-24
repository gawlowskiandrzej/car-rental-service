package org.cr.rental_service.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.cr.rental_service.models.CarMapper;
import org.cr.rental_service.models.dto.CarResponse;
import org.cr.rental_service.models.entity.Car;
import org.cr.rental_service.repository.CarRepository;
import org.hibernate.query.IllegalQueryOperationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {
    private final CarRepository repository;
    private final CarMapper carMapper;

    public List<CarResponse> getCars() {
        return repository
                .findAll()
                .stream()
                .map(carMapper::toResponse)
                .toList();
    }
    public Page<CarResponse> getCars(String phrase, Pageable page, Sort.Direction sortType)
    {
        Pageable pageable = PageRequest.of(
                page.getPageNumber(),
                page.getPageSize(),
                Sort.by(sortType, "brand")
        );

        return repository.findByPhrase(phrase, pageable)
                .map(carMapper::toResponse);
    }
    @Transactional
    public void reserveCar(Long carId) {
        final Car car = repository.findById(carId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car not found: " + carId
                ));

        if (Boolean.TRUE.equals(car.getIsCarReserved())) {
            throw new IllegalQueryOperationException("Car is already reserved");
        }

        car.setIsCarReserved(true);
    }
    
    @Transactional
    public void unReserveCar(Long carId) {
        final Car car = repository.findById(carId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car not found: " + carId
                ));

        if (Boolean.FALSE.equals(car.getIsCarReserved())) {
            throw new IllegalQueryOperationException("Car isn't reserved");
        }

        car.setIsCarReserved(false);
    }
}
