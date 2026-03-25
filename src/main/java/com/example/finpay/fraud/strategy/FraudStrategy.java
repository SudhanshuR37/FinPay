package com.example.finpay.fraud.strategy;

import com.example.finpay.entity.Payment;

public interface FraudStrategy {

    boolean check(Payment payment);
}
