package com.example.finpay.fraud.strategy.impl;

import com.example.finpay.fraud.strategy.FraudStrategy;
import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Component;

@Component
public class VelocityFraudStrategy implements FraudStrategy {

    @Override
    public boolean check(Payment payment) {

        // simulate velocity check

        return true;
    }
}