package org.cr.insurance_service.interfaces;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import org.cr.insurance_service.types.*;

import javax.xml.datatype.DatatypeConfigurationException;

@WebService(
        name = "InsuranceService",
        targetNamespace = "http://service.soap_service.cr.org/"
)
public interface Insurable {
    @WebMethod(operationName = "issue")
    public PolicyResponse issuePolicy(@WebParam(name = "request") RentalRequest request) throws DatatypeConfigurationException, FaultInfo;

    @WebMethod(operationName = "cancel")
    public CancelPolicyResponse cancelPolicy(@WebParam(name = "request")CancelPolicyRequest request) throws FaultInfo;

}
