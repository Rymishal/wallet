package com.privat.wallet.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
public class WalletHistory {
    private UUID id;
    private BigDecimal balance;
    private Instant changeTime;
}
