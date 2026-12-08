package org.cr.soap_service.service;

import jdk.jfr.Timespan;
import org.cr.soap_service.models.Converter;
import org.cr.soap_service.types.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Currency;
import java.util.Locale;
import java.util.Random;

@Service
public class PolicyService {

    private BigDecimal calculatePrice(Integer carTypeMultiplayer, LocalTime rentTime, LocalTime licenceDuration, Integer driverOld){
        return new BigDecimal(carTypeMultiplayer*rentTime.toNanoOfDay()*licenceDuration.toNanoOfDay()*driverOld);
    }
//    private LocalTime getRentTime(LocalTime start, LocalTime end){
//        return end.toEpochSecond()-start.toEpochSecond();
//    }
    public InsurancePremium quote(CalculatePremiumRequest request) throws FaultInfo {
        if (request == null) throw new FaultInfo(FaultCode.NULL_REQUEST, "Invalid request");
//        BigDecimal premium = calculatePrice(
//                Converter.getCarTypeMultiplayer(request.getCarType()),
//
//                );
        //return new InsurancePremium(premium, Currency.getInstance(Locale.US));
        return null;
    }
}
