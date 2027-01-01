package org.cr.soap_service.models;

import org.cr.soap_service.interfaces.PremiumCalculation;
import org.cr.soap_service.types.RentalRequest;
import org.cr.soap_service.types.CarType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class StandardPremiumCalculator implements PremiumCalculation {

    @Override
    public BigDecimal calculate(RentalRequest request) {
        return getFinalPrice(
                getCarPriceRate(request.getCarType()),
                request.duration(),
                request.getDriver().licenseYears(),
                request.getDriver().driverAge(request.getStartDate().toGregorianCalendar().toZonedDateTime().toLocalDate()));
    }

    private BigDecimal getCarPriceRate(CarType carType){
        return switch  (carType){
            case CARGO -> new BigDecimal("1");
            case ECONOMY -> new BigDecimal("1");
            case PREMIUM -> new BigDecimal("1");
        };
    }
    private BigDecimal getFinalPrice(
            BigDecimal carTypeMultiplier,
            BigDecimal rentTime,
            Integer licenceDuration,
            Integer driverOld
    ) {
        BigDecimal ageFactor = BigDecimal.ONE
                .add(BigDecimal.valueOf(driverOld).divide(BigDecimal.valueOf(8), RoundingMode.HALF_DOWN));

        BigDecimal licenceFactor = BigDecimal.ONE
                .add(BigDecimal.valueOf(licenceDuration).divide(BigDecimal.valueOf(9), RoundingMode.HALF_DOWN));

        return carTypeMultiplier
                .multiply(rentTime)
                .multiply(ageFactor)
                .multiply(licenceFactor);
    }
}
