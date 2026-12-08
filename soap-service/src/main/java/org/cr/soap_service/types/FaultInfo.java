package org.cr.soap_service.types;


import lombok.Data;

@Data
public class FaultInfo extends Exception {
    protected FaultCode faultCode;
    protected String message;

    public FaultInfo(FaultCode faultCode, String message) {
        this.faultCode = faultCode;
        this.message = message;
    }
}
