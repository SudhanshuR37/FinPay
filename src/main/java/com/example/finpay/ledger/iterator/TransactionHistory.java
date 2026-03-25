package com.example.finpay.ledger.iterator;

import com.example.finpay.entity.Transaction;
import com.example.finpay.ledger.iterator.impl.TransactionIteratorImpl;

import java.util.List;

public class TransactionHistory implements TransactionCollection {

    private final List<Transaction> transactions;

    public TransactionHistory(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public TransactionIterator iterator() {

        return new TransactionIteratorImpl(transactions);
    }
}
