package com.example.finpay.payment.factory;

import com.example.finpay.enums.PaymentType;
import com.example.finpay.payment.decorator.impl.LoggingDecorator;
import com.example.finpay.payment.decorator.impl.RetryDecorator;
import com.example.finpay.payment.processor.PaymentProcessor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PaymentProcessorFactory {

    private final Map<String, PaymentProcessor> processorMap;

    public PaymentProcessorFactory(Map<String, PaymentProcessor> processorMap) {
        this.processorMap = processorMap;
    }

    public PaymentProcessor getProcessor(PaymentType type) {

        PaymentProcessor processor = processorMap.get(type.name().toLowerCase() + "PaymentProcessor");

        processor = new LoggingDecorator(processor);
        processor = new RetryDecorator(processor);

        return processorMap.get(type.name().toLowerCase() + "PaymentProcessor");
    }
}
