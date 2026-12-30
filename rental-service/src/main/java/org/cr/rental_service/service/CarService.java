package org.cr.rental_service.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.cr.rental_service.models.CarMapper;
import org.cr.rental_service.models.dto.CarApiResponse;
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
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CarService {
    private final CarRepository repository;
    private final CarMapper carMapper;

    public List<CarApiResponse> getCars() {
        return repository
                .findAll()
                .stream()
                .map(carMapper::toApiResponse)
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
    public Car reserveCar(Long carId, UUID uuid) {
        final Car car = repository.findById(carId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car not found: " + carId
                ));

        if (Boolean.TRUE.equals(car.getIsCarReserved())) {
            throw new IllegalQueryOperationException("Car is already reserved");
        }
        car.setReservedBy(uuid);
        car.setIsCarReserved(true);
        repository.save(car);
        return car;
    }
    
    @Transactional
    public void unReserveCar(UUID uuid) {
        final Car car = repository.findByReservedBy(uuid)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Car not found with uuid: " + uuid
                ));

        if (Boolean.FALSE.equals(car.getIsCarReserved())) {
            throw new IllegalQueryOperationException("Car isn't reserved");
        }
        car.setReservedBy(null);
        car.setIsCarReserved(false);
    }
}
