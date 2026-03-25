package com.example.finpay.ledger.iterator.impl;

import com.example.finpay.entity.Transaction;
import com.example.finpay.ledger.iterator.TransactionIterator;


import java.util.List;

public class TransactionIteratorImpl implements TransactionIterator {

    private final List<Transaction> transactions;

    private int position = 0;

    public TransactionIteratorImpl(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public boolean hasNext() {
        return position < transactions.size();
    }

    @Override
    public Transaction next() {
        return transactions.get(position++);
    }
}
