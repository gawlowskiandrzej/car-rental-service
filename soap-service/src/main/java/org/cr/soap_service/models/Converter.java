package org.cr.soap_service.models;

import org.cr.soap_service.types.CarTypes;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class Converter {
    static public DecimalFormat getCarTypeMultiplayer(CarTypes cartType){
        return switch  (cartType){
            case CARGO -> new DecimalFormat("0.6");
            case ECONOMY -> new DecimalFormat("0.3");
            case PREMIUM -> new DecimalFormat("0.9");
            default -> throw new IllegalStateException("Unexpected value: " + cartType);
        };
    }
}
