package org.cr.insurance_service.repository;

import org.cr.insurance_service.entity.InsurancePremium;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsurancePremiumRepository extends JpaRepository<InsurancePremium, Long> {
}
