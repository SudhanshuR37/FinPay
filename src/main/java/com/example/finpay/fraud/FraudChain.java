package com.example.finpay.fraud;

import com.example.finpay.fraud.chain.impl.AmountFraudHandler;
import com.example.finpay.fraud.chain.impl.BlacklistFraudHandler;
import com.example.finpay.fraud.chain.FraudHandler;
import com.example.finpay.fraud.chain.impl.VelocityFraudHandler;
import com.example.finpay.entity.Payment;
import org.springframework.stereotype.Component;

@Component
public class FraudChain {

    private final FraudHandler chain;

    public FraudChain(
            AmountFraudHandler amount,
            VelocityFraudHandler velocity,
            BlacklistFraudHandler blacklist
    ) {

        amount.setNext(velocity).setNext(blacklist);

        this.chain = amount;
    }

    public boolean check(Payment payment) {
        return chain.handle(payment);
    }
}
