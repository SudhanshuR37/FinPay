package com.example.finpay.fraud;

import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Service;

@Service
public class RealFraudService implements FraudService {

    @Override
    public boolean check(Payment payment) {

        System.out.println("Real fraud check executed");

        return true;
    }
}
