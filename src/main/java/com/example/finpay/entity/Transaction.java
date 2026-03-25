package com.example.finpay.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.finpay.ledger.visitor.TransactionVisitor;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromAccount;

    private String toAccount;

    private BigDecimal amount;

    private String currency;

    private String referenceId;

    private LocalDateTime createdAt;

    public void accept(TransactionVisitor visitor) {
        visitor.visit(this);
    }
}
