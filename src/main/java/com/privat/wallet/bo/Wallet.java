package com.privat.wallet.bo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
public class Wallet {
    private UUID id;
    private BigDecimal currentBalance;
    private List<WalletHistory> history;
    private List<Transaction> transactions;
}
