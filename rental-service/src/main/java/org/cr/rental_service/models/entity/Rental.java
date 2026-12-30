//package org.cr.rental_service.models.entity;
//
//import jakarta.persistence.*;
//import lombok.*;
//import org.cr.rental_service.models.RentalStatus;
//
//import java.math.BigDecimal;
//import java.time.OffsetDateTime;
//
//@Entity
//@Table(name = "RENTALS")
//@AllArgsConstructor
//@NoArgsConstructor
//@Data
//@Builder
//public class Rental {
//    @Id
//    @GeneratedValue
//    @Column(name = "RENTAL_ID")
//    private long id;
//    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
//    @JoinColumn(name = "CAR_ID")
//    private Car car;
//    @Column(name = "START_RENT_DATE")
//    private OffsetDateTime startDate;
//    @Column(name = "END_RENT_DATE")
//    private OffsetDateTime endDate;
//    @Column(name = "TOTAL_PRICE")
//    private BigDecimal totalPrice;
//    @Column(name = "RENTAL_STATUS")
//    @Enumerated(EnumType.STRING)
//    private RentalStatus rentalStatus;
//    @Column(name = "INSURANCE_POLICY_NUMBER")
//    private String insurancePolicyNumber;
//    @Column(name = "EXTERNAL_REQUEST_NUMBER")
//    private String externalRequestNumber;
//}
