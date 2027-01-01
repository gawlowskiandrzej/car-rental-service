package org.cr.rental_service.controller;

import lombok.RequiredArgsConstructor;
import org.cr.rental_service.models.dto.CarApiResponse;
import org.cr.rental_service.models.dto.CarResponse;
import org.cr.rental_service.service.CarService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CarController {
   private final CarService service;

   @GetMapping(path = "/api/cars")
   public List<CarApiResponse> getCars(){
        return service.getCars();
   }

//    @GetMapping(path = "/api/cars", params = {"search", "sort"})
//    public Page<CarResponse> getCars(
//            @RequestParam String search,
//            Pageable page,
//            @RequestParam Sort.Direction sort
//    ) {
//        return service.getCars(search, page, sort);
//    }
}
