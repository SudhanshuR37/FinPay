package com.example.finpay.fraud.chain.impl;

import com.example.finpay.entity.Payment;

import com.example.finpay.fraud.chain.FraudHandler;

import org.springframework.stereotype.Component;

@Component
public class BlacklistFraudHandler extends FraudHandler {

    @Override
    protected boolean check(Payment payment) {

        // simulate blacklist check

        return true;
    }
}
