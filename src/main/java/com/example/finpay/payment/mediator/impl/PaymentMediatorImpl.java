package com.example.finpay.payment.mediator.impl;

import com.example.finpay.fraud.FraudService;
import com.example.finpay.ledger.service.LedgerService;
import com.example.finpay.notification.PaymentEventPublisher;
import com.example.finpay.notification.event.PaymentEvent;
import com.example.finpay.entity.Payment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import com.example.finpay.payment.mediator.PaymentMediator;

@Component
@RequiredArgsConstructor
public class PaymentMediatorImpl implements PaymentMediator {

    private final FraudService fraudService;
    private final LedgerService ledgerService;
    private final PaymentEventPublisher publisher;

    @Override
    public void process(Payment payment) {

        boolean safe = fraudService.check(payment);

        if (!safe) {
            throw new RuntimeException("Fraud detected");
        }

        ledgerService.createEntry(payment);

        publisher.publish(new PaymentEvent(payment));
    }
}