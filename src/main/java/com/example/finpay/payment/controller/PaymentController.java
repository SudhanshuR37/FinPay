package com.example.finpay.payment.controller;

import com.example.finpay.entity.Payment;
import com.example.finpay.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping
    public Payment process(@RequestBody Payment payment) {
        return service.processPayment(payment);
    }
}
