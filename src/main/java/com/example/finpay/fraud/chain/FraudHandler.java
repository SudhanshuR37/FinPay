package com.example.finpay.fraud.chain;

import com.example.finpay.entity.Payment;

public abstract class FraudHandler {

    private FraudHandler next;

    public FraudHandler setNext(FraudHandler next) {
        this.next = next;
        return next;
    }

    public boolean handle(Payment payment) {

        if (!check(payment)) {
            return false;
        }

        if (next == null) {
            return true;
        }

        return next.handle(payment);
    }

    protected abstract boolean check(Payment payment);
}
