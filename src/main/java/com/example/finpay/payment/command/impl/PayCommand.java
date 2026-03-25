package com.example.finpay.payment.command.impl;

import com.example.finpay.entity.Payment;
import com.example.finpay.payment.facade.PaymentFacade;
import lombok.RequiredArgsConstructor;

import com.example.finpay.payment.command.PaymentCommand;

@RequiredArgsConstructor
public class PayCommand implements PaymentCommand {

    private final PaymentFacade facade;

    private final Payment payment;

    private Payment result;

    public Payment getResult() {
        return result;
    }

    @Override
    public void execute() {
        result = facade.processPayment(payment);
    }
}
