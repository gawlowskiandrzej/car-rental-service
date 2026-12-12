package org.cr.insurance_service.types;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FaultInfo extends Exception {
    private FaultCode faultCode;
    private String message;
}
