package org.cr.insurance_service.service;

import lombok.RequiredArgsConstructor;
import org.cr.insurance_service.entity.Insurance;
import org.cr.insurance_service.models.InsuranceMapper;
import org.cr.insurance_service.repository.InsuranceRepository;
import org.cr.insurance_service.types.PolicyResponse;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceMapper insuranceMapper;
    private final InsuranceRepository repository;

    public void save(PolicyResponse response){
        final Insurance entity = insuranceMapper.toEntity(response);
        repository.save(entity);
    }
}
