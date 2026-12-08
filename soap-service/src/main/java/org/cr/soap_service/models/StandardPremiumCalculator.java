package org.cr.soap_service.models;

import org.cr.soap_service.interfaces.PremiumCalculation;
import org.cr.soap_service.types.CalculatePremiumRequest;
import org.cr.soap_service.types.CarType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class StandardPremiumCalculator implements PremiumCalculation {

    @Override
    public BigDecimal calculate(CalculatePremiumRequest request) {

        return getFinalPrice(
                getCarPriceRate(request.getCarType()),
                request.duration(),
                request.getDriver().licenseYears(),
                request.getDriver().driverAge(request.getStartDate().toGregorianCalendar().toZonedDateTime().toLocalDate()));
    }

    private BigDecimal getCarPriceRate(CarType carType){
        return switch  (carType){
            case CARGO -> new BigDecimal("0.6");
            case ECONOMY -> new BigDecimal("0.3");
            case PREMIUM -> new BigDecimal("0.9");
        };
    }
    private BigDecimal getFinalPrice(BigDecimal carTypeMultiplayer, BigDecimal rentTime, Integer licenceDuration, Integer driverOld){
        return carTypeMultiplayer
                .multiply(rentTime)
                .multiply(BigDecimal.valueOf(licenceDuration))
                .multiply(BigDecimal.valueOf(driverOld));
    }
}
