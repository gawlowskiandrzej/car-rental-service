package org.cr.gateway.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.cr.gateway.model.dto.CarResponse;
import org.cr.gateway.model.dto.RentalAggregateResponse;
import org.cr.gateway.model.dto.RentalInput;
import org.cr.gateway.model.dto.RentalStatusResponse;
import org.cr.gateway.service.CarRentalService;
import org.springframework.web.bind.annotation.*;

import java.util.*;


@RestController
@RequiredArgsConstructor
@Slf4j
public class CarRentalController {
    private final CarRentalService service;

    @PostMapping("/car/rental/{carId}")
    public UUID rent(
            @PathVariable Long carId,
            @RequestBody RentalInput request
    ) {
        return service.sendRequest(request, carId);
    }

    @GetMapping("/car/rental/status/{uuid}")
    public RentalStatusResponse checkStatus(
            @PathVariable UUID uuid
    ) {
        return service.getRentalStatus(uuid);
    }

    @GetMapping("/car/rental/result/{uuid}")
    public RentalAggregateResponse getResult(
            @PathVariable UUID uuid
    ) {
        return service.getResult(uuid);
    }

    @GetMapping("/car")
    public List<CarResponse> getCars(){
        return service.getCars();
    }

}
