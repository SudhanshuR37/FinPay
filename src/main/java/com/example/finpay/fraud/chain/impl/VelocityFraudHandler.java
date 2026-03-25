package com.example.finpay.fraud.chain.impl;

import com.example.finpay.entity.Payment;

import com.example.finpay.fraud.chain.FraudHandler;

import org.springframework.stereotype.Component;

@Component
public class VelocityFraudHandler extends FraudHandler {

    @Override
    protected boolean check(Payment payment) {

        // simulate velocity check

        return true;
    }
}
