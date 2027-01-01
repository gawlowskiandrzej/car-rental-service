package org.cr.rental_service.models.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cr.rental_service.models.CarType;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "Cars")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Car {
    @Id
    @GeneratedValue
    @Column(name = "CAR_ID")
    private Long id;
    @Column(name = "BRAND")
    private String brand;
    @Column(name = "RESERVED_BY")
    private UUID reservedBy;
    @Column(name = "MODEL")
    private String model;
    @Column(name = "IMAGE_URL")
    private String imageUrl;
    @Column(name = "PRICE")
    private BigDecimal price;
    @Column(name = "IS_CAR_RESERVED")
    private Boolean isCarReserved;
    @Column(name = "CAR_TYPE")
    private CarType carType;
}
