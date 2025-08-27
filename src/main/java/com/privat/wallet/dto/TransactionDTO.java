package com.privat.wallet.dto;

import com.privat.wallet.bo.TransactionType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
public class TransactionDTO {
    private UUID id;
    private BigDecimal amount;
    private String description;
    private TransactionType type;
    private Instant createdAt;
}
