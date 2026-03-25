package com.example.finpay.config;

import java.util.HashMap;
import java.util.Map;

public class CurrencyCache {

    private static final CurrencyCache INSTANCE =
            new CurrencyCache();

    private final Map<String, String> currencies =
            new HashMap<>();

    private CurrencyCache() {

        currencies.put("INR", "India");
        currencies.put("USD", "USA");
    }

    public static CurrencyCache getInstance() {
        return INSTANCE;
    }

    public String get(String currency) {
        return currencies.get(currency);
    }
}
