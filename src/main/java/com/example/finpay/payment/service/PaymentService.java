package com.example.finpay.payment.service;

import com.example.finpay.entity.Payment;
import com.example.finpay.payment.bridge.BridgePayment;
import com.example.finpay.payment.bridge.MobileChannel;
import com.example.finpay.payment.bridge.UpiBridgePayment;
import com.example.finpay.payment.command.PaymentCommandInvoker;
import com.example.finpay.payment.command.impl.PayCommand;
import com.example.finpay.payment.facade.PaymentFacade;
// import com.example.finpay.payment.processor.PaymentProcessor;
// import com.example.finpay.payment.factory.PaymentProcessorFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// @Service
// @RequiredArgsConstructor
// public class PaymentService {

//     private final PaymentProcessorFactory factory;

//     public Payment processPayment(Payment payment) {

//         PaymentProcessor processor =
//                 factory.getProcessor(payment.getPaymentType());

//         return processor.process(payment);
//     }
// }

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentFacade facade;
    private final PaymentCommandInvoker invoker;


    public Payment processPayment(Payment payment) {
        PayCommand command = new PayCommand(facade, payment);

        invoker.submit(command);

        invoker.process();

        return command.getResult();
    }

    // public Payment processUpiPayment(Payment payment) {
    //     BridgePayment payment =
    //     new UpiBridgePayment(new MobileChannel());

    //     return payment.makePayment(payment);
    // }
}
