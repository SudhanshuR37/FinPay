package com.example.finpay.ledger.visitor;

import com.example.finpay.entity.Transaction;

public interface TransactionVisitor {

    void visit(Transaction transaction);

}
