package org.cr.insurance_service.models;

import org.cr.insurance_service.types.InsurancePremium;
import org.springframework.stereotype.Component;

@Component
public class InsurancePremiumMapper {
    public org.cr.insurance_service.entity.InsurancePremium toEntity(InsurancePremium premium){
        return new org.cr.insurance_service.entity.InsurancePremium(
                null,
                premium.getPremium(),
                premium.getCurrency()
        );
    }
}
