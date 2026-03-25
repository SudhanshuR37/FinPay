package com.example.finpay.ledger.service;

import com.example.finpay.entity.LedgerEntry;
import com.example.finpay.entity.Payment;
import com.example.finpay.entity.Transaction;
import com.example.finpay.ledger.iterator.TransactionCollection;
import com.example.finpay.ledger.iterator.TransactionHistory;
import com.example.finpay.ledger.iterator.TransactionIterator;
import com.example.finpay.ledger.visitor.AuditVisitor;
import com.example.finpay.ledger.visitor.FeeVisitor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LedgerService {

    public LedgerEntry createEntry(Payment payment) {

        return LedgerEntry.builder()
                .debitAccount(payment.getFromAccount())
                .creditAccount(payment.getToAccount())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public void printTransactions(List<Transaction> list) {

        TransactionCollection collection =
                new TransactionHistory(list);

        TransactionIterator iterator =
                collection.iterator();

        while (iterator.hasNext()) {

            Transaction t = iterator.next();

            System.out.println(t.getId());
        }
    }

    public void applyVisitors(Transaction transaction) {
        transaction.accept(new AuditVisitor());

        transaction.accept(new FeeVisitor());
    }
}
