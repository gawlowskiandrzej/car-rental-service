package org.cr.insurance_service.models;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;

import java.util.Currency;

public class CurrencyAdapter extends XmlAdapter<String, Currency> {

    @Override
    public Currency unmarshal(String v) throws Exception {
        return v == null ? null : Currency.getInstance(v);
    }

    @Override
    public String marshal(Currency v) throws Exception {
        return v == null ? null : v.getCurrencyCode();
    }
}
