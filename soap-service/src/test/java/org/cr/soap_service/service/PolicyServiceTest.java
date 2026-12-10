package org.cr.soap_service.service;

import org.cr.soap_service.interfaces.PremiumCalculation;
import org.cr.soap_service.models.PolicyValidator;
import org.cr.soap_service.types.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.xml.datatype.DatatypeConfigurationException;
import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

class PolicyServiceTest {

    private static final String POLICY_NUMBER_PATTERN = "POL-\\d{4}-\\d{6}";

    PolicyService service;
    PremiumCalculation premiumCalculation;
    PolicyValidator validator;

    @BeforeEach
    void setUp() {
        premiumCalculation = mock(PremiumCalculation.class);
        validator = mock(PolicyValidator.class);
        service = new PolicyService(premiumCalculation, validator);
    }

    @Test
    void issue_validRequest_returnsIssuedPolicyWithCalculatedPremium() throws DatatypeConfigurationException, FaultInfo {
        PolicyRequest policyRequest = new PolicyRequest();
        BigDecimal expectedPremium = new BigDecimal("1500.0");
        when(premiumCalculation.calculate(policyRequest)).thenReturn(expectedPremium);

        PolicyResponse response = service.issue(policyRequest);

        assertThat(response.getPolicyStatus()).isEqualTo(PolicyStatus.ISSUED);
        assertThat(response.getPolicyNumber()).matches(POLICY_NUMBER_PATTERN);
        assertThat(response.getIssuedAt()).isNotNull();
    }

    @Test
    void issue_notvalidRequest_throwExpection() throws FaultInfo {
        PolicyRequest policyRequest = new PolicyRequest();
        FaultInfo fault = mock(FaultInfo.class);
        doThrow(fault).when(validator).validatePayload(policyRequest);

        assertThatThrownBy(() -> service.issue(policyRequest)).isSameAs(fault);
        verify(premiumCalculation, never()).calculate(any());
    }

    @Test
    void issue_calledTwice_generatesDifferentSequentialPolicyNumbers() throws DatatypeConfigurationException, FaultInfo {
        when(premiumCalculation.calculate(any())).thenReturn(BigDecimal.TEN);

        String first = service.issue(new PolicyRequest()).getPolicyNumber();
        String second = service.issue(new PolicyRequest()).getPolicyNumber();

        assertThat(first).matches(POLICY_NUMBER_PATTERN);
        assertThat(second).matches(POLICY_NUMBER_PATTERN).isNotEqualTo(first);
    }

    @Test
    void cancel() throws FaultInfo {
        String externalReference = "rental-123";
        CancelPolicyRequest cancelPolicyRequest = new CancelPolicyRequest();
        cancelPolicyRequest.setExternalReference(externalReference);

        CancelPolicyResponse cancelPolicyResponse = service.cancel(cancelPolicyRequest);
        assertThat(cancelPolicyResponse.getExternalReference()).isEqualTo(externalReference);
        assertThat(cancelPolicyResponse.getPolicyStatus()).isEqualTo(PolicyStatus.CANCELLED);
    }
}