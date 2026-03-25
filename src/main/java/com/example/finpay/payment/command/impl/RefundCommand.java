package com.example.finpay.payment.command.impl;

import com.example.finpay.entity.Payment;
import lombok.RequiredArgsConstructor;

import com.example.finpay.payment.command.PaymentCommand;

@RequiredArgsConstructor
public class RefundCommand implements PaymentCommand {

    private final Payment payment;

    @Override
    public void execute() {

        System.out.println("Refund executed for " + payment.getId());
    }
}
