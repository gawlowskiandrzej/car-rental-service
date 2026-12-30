package org.cr.insurance_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cr.insurance_service.models.XMLGregorianCalendarConverter;
import org.cr.insurance_service.types.PolicyStatus;

import javax.xml.datatype.XMLGregorianCalendar;

@Entity
@Table(name = "INSURANCE")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Insurance {
    @Id
    @GeneratedValue
    @Column(name = "INSURANCE_ID")
    private Long id;
    @Column(name = "INSURANCE_STATUS")
    @Enumerated(EnumType.STRING)
    private PolicyStatus policyStatus;
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "INSURANCE_PREMIUM_ID")
    private InsurancePremium premium;
    @Column(name = "INSURANCE_POLICY_NUMBER")
    private String insurancePolicyNumber;
    @Column(name = "EXTERNAL_REQUEST_NUMBER")
    private String externalRequestNumber;
    @Column(name = "ISSUED_AT")
    @Convert(converter = XMLGregorianCalendarConverter.class)
    private XMLGregorianCalendar issuedAt;
}
