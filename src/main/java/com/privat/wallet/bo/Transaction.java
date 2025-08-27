package com.privat.wallet.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
public class Transaction {
    private UUID id;
    private BigDecimal amount;
    private String description;
    private TransactionType type;
    private Instant createdAt;
}
