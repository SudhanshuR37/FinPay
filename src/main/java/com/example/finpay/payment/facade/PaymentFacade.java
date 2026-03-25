package com.example.finpay.payment.facade;

import com.example.finpay.fraud.FraudChain;
import com.example.finpay.entity.Payment;
import com.example.finpay.payment.factory.PaymentProcessorFactory;
import com.example.finpay.payment.mediator.PaymentMediator;
import com.example.finpay.payment.processor.PaymentProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentFacade {

    private final FraudChain fraudChain;

    private final PaymentProcessorFactory factory;

    private final PaymentMediator mediator;

    public Payment process(Payment payment) {
        PaymentProcessor processor =
                factory.getProcessor(payment.getPaymentType());

        Payment result = processor.process(payment);

        mediator.process(result);

        return result;
    }

    public Payment processPayment(Payment payment) {

        boolean safe = fraudChain.check(payment);

        if (!safe) {
            throw new RuntimeException("Fraud detected");
        }

        PaymentProcessor processor =
                factory.getProcessor(payment.getPaymentType());

        return processor.process(payment);
    }
}
