package com.privat.wallet.converters;

import com.privat.wallet.bo.Transaction;
import com.privat.wallet.bo.Wallet;
import com.privat.wallet.bo.WalletHistory;
import com.privat.wallet.dto.TransactionDTO;
import com.privat.wallet.dto.WalletDTO;
import com.privat.wallet.dto.WalletHistoryDTO;
import com.privat.wallet.entities.TransactionEntity;
import com.privat.wallet.entities.WalletEntity;
import com.privat.wallet.entities.WalletHistoryEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class WalletConverter {

    private final WalletHistoryConverter walletHistoryConverter;

    private final TransactionConverter transactionConverter;

    public void fromDTO(WalletDTO source, Wallet destination) {
        destination.setId(source.getId());
        destination.setCurrentBalance(source.getCurrentBalance() != null
                ? source.getCurrentBalance() : BigDecimal.ZERO);
    }

    public void toDTO(Wallet source, WalletDTO destination) {
        destination.setId(source.getId());
        destination.setCurrentBalance(source.getCurrentBalance());
        destination.setHistory(source.getHistory() != null
                ? source.getHistory().stream()
                .map(walletHistory -> {
                    WalletHistoryDTO result = new WalletHistoryDTO();
                    walletHistoryConverter.toDTO(walletHistory, result);
                    return result;
                })
                .collect(Collectors.toList())
                : null);
        destination.setTransactions(source.getTransactions() != null
                ? source.getTransactions().stream()
                .map(transaction -> {
                    TransactionDTO result = new TransactionDTO();
                    transactionConverter.toDTO(transaction, result);
                    return result;
                })
                .collect(Collectors.toList())
                : null);
    }

    public void fromEntity(WalletEntity source, Wallet destination) {
        destination.setId(source.getId());
        destination.setCurrentBalance(source.getCurrentBalance());
        destination.setHistory(source.getHistory() != null
                ? source.getHistory().stream()
                .map(walletHistory -> {
                    WalletHistory result = new WalletHistory();
                    walletHistoryConverter.fromEntity(walletHistory, result);
                    return result;
                })
                .collect(Collectors.toList())
                : null);
        destination.setTransactions(source.getTransactions() != null
                ? source.getTransactions().stream()
                .map(transaction -> {
                    Transaction result = new Transaction();
                    transactionConverter.fromEntity(transaction, result);
                    return result;
                })
                .collect(Collectors.toList())
                : null);
    }

    public void toEntity(Wallet source, WalletEntity destination) {
        destination.setId(source.getId());
        destination.setCurrentBalance(source.getCurrentBalance());
        destination.setHistory(source.getHistory() != null
                ? source.getHistory().stream()
                .map(walletHistory -> {
                    WalletHistoryEntity result = new WalletHistoryEntity();
                    walletHistoryConverter.toEntity(walletHistory, result);
                    return result;
                })
                .collect(Collectors.toList())
                : null);
        destination.setTransactions(source.getTransactions() != null
                ? source.getTransactions().stream()
                .map(transaction -> {
                    TransactionEntity result = new TransactionEntity();
                    transactionConverter.toEntity(transaction, result);
                    return result;
                })
                .collect(Collectors.toList())
                : null);
    }
}
