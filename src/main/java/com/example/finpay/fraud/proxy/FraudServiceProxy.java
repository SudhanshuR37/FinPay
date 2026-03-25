package com.example.finpay.fraud.proxy;

import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

import com.example.finpay.fraud.FraudService;
import com.example.finpay.fraud.RealFraudService;

@Component
public class FraudServiceProxy implements FraudService {

    private final RealFraudService service;

    private final Map<Long, Boolean> cache = new HashMap<>();

    public FraudServiceProxy(RealFraudService service) {
        this.service = service;
    }

    @Override
    public boolean check(Payment payment) {

        if (cache.containsKey(payment.getId())) {
            return cache.get(payment.getId());
        }

        boolean result = service.check(payment);

        cache.put(payment.getId(), result);

        return result;
    }
}
