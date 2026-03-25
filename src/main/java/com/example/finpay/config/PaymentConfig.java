package com.example.finpay.config;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class PaymentConfig {

    private static PaymentConfig instance;

    private final Map<String, BigDecimal> fees = new HashMap<>();

    private PaymentConfig() {

        fees.put("UPI", new BigDecimal("1"));
        fees.put("NEFT", new BigDecimal("5"));
        fees.put("IMPS", new BigDecimal("3"));
    }

    public static synchronized PaymentConfig getInstance() {

        if (instance == null) {
            instance = new PaymentConfig();
        }

        return instance;
    }

    public BigDecimal getFee(String type) {
        return fees.get(type);
    }
}