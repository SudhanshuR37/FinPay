package com.example.finpay.fraud.strategy.impl;

import com.example.finpay.fraud.strategy.FraudStrategy;
import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Component;

@Component
public class BlacklistFraudStrategy implements FraudStrategy {

    @Override
    public boolean check(Payment payment) {

        // simulate blacklist check

        return true;
    }
}
