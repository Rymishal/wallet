package com.privat.wallet.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
public class WalletDTO {
    private UUID id;
    private BigDecimal currentBalance;
    private List<WalletHistoryDTO> history;
    private List<TransactionDTO> transactions;
}
