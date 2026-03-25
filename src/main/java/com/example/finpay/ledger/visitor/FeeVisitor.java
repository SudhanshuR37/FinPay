package com.example.finpay.ledger.visitor;

import com.example.finpay.entity.Transaction;

import java.math.BigDecimal;

public class FeeVisitor implements TransactionVisitor {

    @Override
    public void visit(Transaction transaction) {

        BigDecimal fee =
                transaction.getAmount()
                        .multiply(new BigDecimal("0.01"));

        System.out.println("Fee calculated: " + fee);
    }
}
