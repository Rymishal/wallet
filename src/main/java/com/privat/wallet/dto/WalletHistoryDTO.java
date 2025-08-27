package com.privat.wallet.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
public class WalletHistoryDTO {
    private UUID id;
    private BigDecimal balance;
    private Instant changeTime;
}
