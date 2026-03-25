package com.example.finpay.fraud.service;

import com.example.finpay.fraud.prototype.impl.FraudRule;
import com.example.finpay.fraud.prototype.impl.FraudRuleRegistry;
import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Service;

@Service
public class FraudRuleEngine {

    public boolean check(Payment payment) {

        FraudRule amountRule =
                FraudRuleRegistry.getRule("amount");

        if (payment.getAmount().doubleValue()
                > amountRule.getThreshold()) {

            return false;
        }

        FraudRule velocityRule =
                FraudRuleRegistry.getRule("velocity");

        // simulate velocity check

        return true;
    }
}
