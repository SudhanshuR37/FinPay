package com.example.finpay.fraud.chain.impl;

import com.example.finpay.entity.Payment;

import com.example.finpay.fraud.chain.FraudHandler;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class AmountFraudHandler extends FraudHandler {

    private static final BigDecimal LIMIT = new BigDecimal("100000");

    @Override
    protected boolean check(Payment payment) {

        return payment.getAmount().compareTo(LIMIT) < 0;
    }
}
