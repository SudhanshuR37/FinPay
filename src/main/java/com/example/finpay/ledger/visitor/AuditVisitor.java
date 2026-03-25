package com.example.finpay.ledger.visitor;

import com.example.finpay.entity.Transaction;

public class AuditVisitor implements TransactionVisitor {

    @Override
    public void visit(Transaction transaction) {

        System.out.println("Audit log for transaction: "
                + transaction.getId());

    }
}
