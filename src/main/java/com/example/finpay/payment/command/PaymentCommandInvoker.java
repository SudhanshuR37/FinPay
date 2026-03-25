package com.example.finpay.payment.command;

import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.Queue;

@Component
public class PaymentCommandInvoker {

    private final Queue<PaymentCommand> queue = new LinkedList<>();

    public void submit(PaymentCommand command) {
        queue.add(command);
    }

    public void process() {

        while (!queue.isEmpty()) {
            queue.poll().execute();
        }
    }
}
