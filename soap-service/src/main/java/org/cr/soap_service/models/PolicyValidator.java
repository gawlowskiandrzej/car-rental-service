package org.cr.soap_service.models;

import org.cr.soap_service.types.CalculatePremiumRequest;
import org.cr.soap_service.types.FaultCode;
import org.cr.soap_service.types.FaultInfo;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PolicyValidator extends Validator<CalculatePremiumRequest> {

    private final static int MIN_DRIVER_AGE = 18;
    private final static int MIN_LICENSE_YEARS = 2;


    @Override
    public void validatePayload(CalculatePremiumRequest request) throws FaultInfo {
        var end = request.getEndDate().toGregorianCalendar().toZonedDateTime().toLocalDate();
        var start = request.getStartDate().toGregorianCalendar().toZonedDateTime().toLocalDate();
        var licenseIssued = request.getDriver().getLicenceIssueDate().toGregorianCalendar().toZonedDateTime().toLocalDate();
        var licenseExpires = request.getDriver().getLicenseExpireDate().toGregorianCalendar().toZonedDateTime().toLocalDate();
        var licenseYears = request.getDriver().licenseYears();
        var driverAge = request.getDriver().driverAge(start);

        if (!end.isAfter(start) || licenseIssued.isAfter(licenseExpires)) {
            throw new FaultInfo(FaultCode.INVALID_DATES, "Invalid dates");
        }
        if (licenseExpires.isBefore(end)) {
            throw new FaultInfo(FaultCode.LICENSE_EXPIRED, "Driving license expires before the end of the rental");
        }
        if (licenseYears < MIN_LICENSE_YEARS) {
            throw new FaultInfo(FaultCode.LICENSE_TOO_SHORT, "Driving license held too short");
        }
        if (driverAge < MIN_DRIVER_AGE) {
            throw new FaultInfo(FaultCode.DRIVER_TOO_YOUNG, "Driver is too young");
        }


    }

    @Override
    protected void validateNullFields(CalculatePremiumRequest request) throws FaultInfo {
        if (request == null
                || request.getDriver() == null
                || request.getCarType() == null
                || request.getStartDate() == null
                || request.getEndDate() == null
                || request.getDriver().getLicenceIssueDate() == null
                || request.getDriver().getLicenseExpireDate() == null
                || request.getDriver().getBirthDate() == null) {
            throw new FaultInfo(FaultCode.NULL_FIELD, "There are some null fields");
        }
    }
}
