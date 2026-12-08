package org.cr.soap_service.models;

import org.cr.soap_service.types.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PolicyValidatorTest {
    private PolicyValidator validator;
    private CalculatePremiumRequest request;
    private Driver driver;

    private final LocalDate startDateOfRent = LocalDate.of(2026, 6,1);

    @BeforeEach
    void setUp() {
        validator = new PolicyValidator();
        request = mock(CalculatePremiumRequest.class);
        driver = mock(Driver.class);

        XMLGregorianCalendar start = xmlDate("2026-06-01");

        when(request.getDriver()).thenReturn(driver);
        when(request.getCarType()).thenReturn(CarType.ECONOMY);

        when(request.getStartDate()).thenReturn(start);
        when(request.getEndDate()).thenReturn(xmlDate("2026-06-02"));

        when(driver.getLicenceIssueDate()).thenReturn(xmlDate("2020-01-01"));
        when(driver.getLicenseExpireDate()).thenReturn(xmlDate("2030-01-01"));
        when(driver.getBirthDate()).thenReturn(xmlDate("1990-01-01"));


        when(driver.licenseYears()).thenReturn(6);
        when(driver.driverAge(startDateOfRent)).thenReturn(30);
    }

    private XMLGregorianCalendar xmlDate(String date) {
        try {
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(date);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Test
    void shouldPassValidationForRequest(){
        assertDoesNotThrow(() -> validator.validatePayload(request));
    }

    @Test
    void shouldThrowExceptionWhenDatesAreInvalid(){
        when(request.getEndDate()).thenReturn(xmlDate("2026-05-01"));

        assertFaultCode(FaultCode.INVALID_DATES);
    }

    @Test
    void shouldThrowExceptionWhenLicenseExperienceIsTooShort() {
        when(driver.licenseYears()).thenReturn(1);
        assertFaultCode(FaultCode.LICENSE_TOO_SHORT);
    }

    @Test
    void shouldThrowExceptionWhenDriverIsTooYoung() {
        when(driver.driverAge(startDateOfRent)).thenReturn(16);
        assertFaultCode(FaultCode.DRIVER_TOO_YOUNG);
    }

    @Test
    void shouldThrowExceptionWhenAnyFieldIsNull() {
        when(request.getDriver()).thenReturn(null);
        assertFaultCode(FaultCode.NULL_FIELD);

        when(request.getCarType()).thenReturn(null);
        assertFaultCode(FaultCode.NULL_FIELD);

        when(request.getStartDate()).thenReturn(null);
        assertFaultCode(FaultCode.NULL_FIELD);

        when(request.getEndDate()).thenReturn(null);
        assertFaultCode(FaultCode.NULL_FIELD);

        when(driver.getLicenceIssueDate()).thenReturn(null);
        assertFaultCode(FaultCode.NULL_FIELD);

        when(driver.getLicenseExpireDate()).thenReturn(null);
        assertFaultCode(FaultCode.NULL_FIELD);

        when(driver.getBirthDate()).thenReturn(null);
        assertFaultCode(FaultCode.NULL_FIELD);
    }

    private void assertFaultCode(FaultCode expectedCode){
        FaultInfo exception = assertThrows(
                FaultInfo.class,
                () -> validator.validate(request)
        );

        assertEquals(expectedCode, exception.getFaultCode());
    }

}