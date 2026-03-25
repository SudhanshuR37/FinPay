package com.example.finpay.common.flyweight;

import java.util.HashMap;
import java.util.Map;

public class CurrencyFactory {

    private static final Map<String, Currency> cache =
            new HashMap<>();

    public static Currency getCurrency(String code) {

        if (cache.containsKey(code)) {
            return cache.get(code);
        }

        Currency currency;

        switch (code) {

            case "INR":
                currency = new Currency("INR", "India");
                break;

            case "USD":
                currency = new Currency("USD", "USA");
                break;

            default:
                currency = new Currency(code, "Unknown");
        }

        cache.put(code, currency);

        return currency;
    }
}