package com.example.finpay.fraud;

import com.example.finpay.entity.Payment;

public interface FraudService {

    boolean check(Payment payment);

}
