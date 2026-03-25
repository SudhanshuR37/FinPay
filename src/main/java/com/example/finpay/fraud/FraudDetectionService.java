package com.example.finpay.fraud;

import com.example.finpay.fraud.strategy.FraudStrategy;
import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FraudDetectionService {

    private final List<FraudStrategy> strategies;

    public FraudDetectionService(List<FraudStrategy> strategies) {
        this.strategies = strategies;
    }

    public boolean checkFraud(Payment payment) {

        for (FraudStrategy strategy : strategies) {

            if (!strategy.check(payment)) {
                return false;
            }
        }

        return true;
    }
}
