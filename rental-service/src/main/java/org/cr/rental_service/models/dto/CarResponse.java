package org.cr.rental_service.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarResponse extends RentalResponse {
    private String brand;
    private String imageUrl;
    private String model;
    private BigDecimal price;

    public CarResponse(String externalReference, InsuranceStatus status, String brand, String imageUrl, String model, BigDecimal price) {
        super(externalReference, "rental", status);
        this.brand = brand;
        this.imageUrl = imageUrl;
        this.model = model;
        this.price = price;
    }
}
