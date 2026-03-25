package com.example.finpay.payment.processor;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.finpay.bank.BankClient;
import com.example.finpay.bank.BankFactory;
import com.example.finpay.config.PaymentConfig;
import com.example.finpay.entity.Payment;
import com.example.finpay.enums.PaymentStatus;
import com.example.finpay.fraud.FraudChain;
import com.example.finpay.fraud.FraudDetectionService;
import com.example.finpay.fraud.FraudService;
import com.example.finpay.fraud.service.FraudRuleEngine;
import com.example.finpay.ledger.service.LedgerService;
import com.example.finpay.notification.PaymentEventPublisher;
import com.example.finpay.notification.event.PaymentEvent;
import com.example.finpay.payment.memento.PaymentCaretaker;
import com.example.finpay.payment.state.PaymentContext;
import com.example.finpay.payment.state.impl.InitiatedState;

public abstract class AbstractPaymentProcessor implements PaymentProcessor {

    // @Autowired
    // private FraudDetectionService fraudDetectionService;

    @Autowired
    private FraudChain fraudChain;

    @Autowired
    private PaymentEventPublisher publisher;

    @Autowired
    private BankFactory bankFactory;

    @Autowired
    private LedgerService ledgerService;

    @Autowired
    private FraudService fraudService;

    @Autowired
    private FraudRuleEngine fraudRuleEngine;

    @Override
    public Payment process(Payment payment) {

        PaymentCaretaker caretaker =
        new PaymentCaretaker();

        caretaker.save(payment);

        try {

            validate(payment);

            fraudCheck(payment);

            applyFees(payment);

            executeStateFlow(payment);

            payment.setStatus(PaymentStatus.PROCESSING);

            executePayment(payment);

            updateLedger(payment);

            sendNotification(payment);

            payment.setStatus(PaymentStatus.SUCCESS);

            publisher.publish(new PaymentEvent(payment));

        } catch (Exception e) {
            payment = caretaker.restore();

            throw e;
        }

        return payment;
    }

    protected void validate(Payment payment) {
        if (payment.getAmount().doubleValue() <= 0) {
            throw new RuntimeException("Invalid payment amount");
        }
    }

    // protected void fraudCheck(Payment payment) {
    //     boolean safe = fraudDetectionService.checkFraud(payment);

    //     if(!safe) {
    //         throw new RuntimeException("Fraud detected");
    //     }
    // }

    // protected void fraudCheck(Payment payment) {

    //     boolean safe = fraudChain.check(payment);

    //     if (!safe) {
    //         throw new RuntimeException("Fraud detected");
    //     }
    // }

    private void applyFees(Payment payment) {

        PaymentConfig config = PaymentConfig.getInstance();

        BigDecimal fee =
                config.getFee(payment.getPaymentType().name());

        payment.setAmount(
                payment.getAmount().add(fee)
        );
    }

    // protected void fraudCheck(Payment payment) {

    //     boolean safe = fraudService.check(payment);

    //     if (!safe) {
    //         throw new RuntimeException("Fraud detected");
    //     }
    // }

    protected void fraudCheck(Payment payment) {

        boolean safe = fraudRuleEngine.check(payment);

        if (!safe) {
            throw new RuntimeException("Fraud detected");
        }
    }

    // protected abstract void executePayment(Payment payment);

    protected void executePayment(Payment payment) {

        BankClient bank =
                bankFactory.getBank("hdfcBankAdapter");

        bank.transfer(payment);
    }

    protected void updateLedger(Payment payment) {

        ledgerService.createEntry(payment);
    }

    protected void sendNotification(Payment payment) {
        // notification placeholder
    }

    protected void executeStateFlow(Payment payment) {

       PaymentContext context =
                new PaymentContext(new InitiatedState(), payment);

        context.process();
        context.process();
    }
}
