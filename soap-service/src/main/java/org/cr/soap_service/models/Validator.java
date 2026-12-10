package org.cr.soap_service.models;

import org.cr.soap_service.types.FaultCode;
import org.cr.soap_service.types.FaultInfo;
import org.springframework.stereotype.Component;

@Component
public abstract class Validator<T> {
    public void required(Object request) throws FaultInfo {
        if (request == null) throw new FaultInfo(FaultCode.NULL_REQUEST, "Invalid request");
    }

    protected final void validate(T request) throws FaultInfo {
        required(request);
        validateNullFields(request);
        validatePayload(request);
    }

    protected abstract void validatePayload(T request) throws FaultInfo;
    protected abstract void validateNullFields(T request) throws FaultInfo;
}
