package com.example.finpay.fraud.prototype.impl;

import java.util.HashMap;
import java.util.Map;

public class FraudRuleRegistry {

    private static final Map<String, FraudRule> rules =
            new HashMap<>();

    static {

        rules.put("amount",
                new FraudRule("amount", 100000));

        rules.put("velocity",
                new FraudRule("velocity", 5));
    }

    public static FraudRule getRule(String name) {

        return rules.get(name).clone();
    }
}
