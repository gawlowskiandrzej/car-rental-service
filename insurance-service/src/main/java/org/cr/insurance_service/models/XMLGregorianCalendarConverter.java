package org.cr.insurance_service.models;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Converter
public class XMLGregorianCalendarConverter implements AttributeConverter<XMLGregorianCalendar, LocalDateTime> {

    @Override
    public LocalDateTime convertToDatabaseColumn(XMLGregorianCalendar calendar) {
        if (calendar == null) {
            return null;
        }

        return calendar.toGregorianCalendar()
                .toZonedDateTime()
                .toLocalDateTime();
    }

    @Override
    public XMLGregorianCalendar convertToEntityAttribute(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }

        var gregorianCalendar = java.util.GregorianCalendar.from(
                dateTime.atZone(ZoneId.systemDefault())
        );

        try {
            return javax.xml.datatype.DatatypeFactory
                    .newInstance()
                    .newXMLGregorianCalendar(gregorianCalendar);
        } catch (DatatypeConfigurationException e) {
            throw new RuntimeException(e);
        }
    }
}
