package org.cr.insurance_service.types;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CancelPolicyRequest {
    private String externalReference;
}
