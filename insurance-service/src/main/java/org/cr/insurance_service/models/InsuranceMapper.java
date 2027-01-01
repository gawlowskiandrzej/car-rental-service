package org.cr.insurance_service.models;

import lombok.RequiredArgsConstructor;
import org.cr.insurance_service.entity.Insurance;
import org.cr.insurance_service.entity.InsurancePremium;
import org.cr.insurance_service.types.PolicyResponse;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InsuranceMapper {
    private final InsurancePremiumMapper premiumMapper;

    public Insurance toEntity(PolicyResponse response){
        final InsurancePremium premium = premiumMapper.toEntity(response.getInsurancePremium());

        return new Insurance(
                null,
                response.getPolicyStatus(),
                premium,
                response.getPolicyNumber(),
                response.getExternalReference(),
                response.getIssuedAt()
        );
    }
}
