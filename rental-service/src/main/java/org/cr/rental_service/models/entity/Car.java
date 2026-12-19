package org.cr.rental_service.models.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "Cars")
@Data
@NoArgsConstructor
public class Car {
    @Id
    @GeneratedValue
    @Column(name = "CAR_ID")
    private long id;
    @Column(name = "BRAND")
    private String brand;
    @Column(name = "MODEL")
    private String model;
    @Column(name = "IMAGE_URL")
    private String imageUrl;
    @Column(name = "PRICE")
    private BigDecimal price;
}
