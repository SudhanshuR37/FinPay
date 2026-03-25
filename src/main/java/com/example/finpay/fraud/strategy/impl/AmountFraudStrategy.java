package com.example.finpay.fraud.strategy.impl;

import com.example.finpay.fraud.strategy.FraudStrategy;
import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class AmountFraudStrategy implements FraudStrategy {

    private static final BigDecimal LIMIT = new BigDecimal("100000");

    @Override
    public boolean check(Payment payment) {

        return payment.getAmount().compareTo(LIMIT) < 0;
    }
}