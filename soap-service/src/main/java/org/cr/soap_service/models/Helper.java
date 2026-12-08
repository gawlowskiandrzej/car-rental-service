package org.cr.soap_service.models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Helper {
    public static BigDecimal diffTwoDates(LocalDate start, LocalDate end) {
        long diffDays = Math.abs(ChronoUnit.DAYS.between(start, end));

        return BigDecimal.valueOf(diffDays)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
