package com.privat.wallet.converters;

import com.privat.wallet.bo.Transaction;
import com.privat.wallet.bo.TransactionType;
import com.privat.wallet.dto.TransactionDTO;
import com.privat.wallet.entities.TransactionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class TransactionConverter {

    public void toDTO(Transaction source, TransactionDTO destination) {
        destination.setId(source.getId());
        destination.setAmount(source.getAmount());
        destination.setDescription(source.getDescription());
        destination.setType(source.getType());
    }

    public void toEntity(Transaction source, TransactionEntity destination) {
        destination.setId(source.getId());
        destination.setAmount(source.getAmount() != null ? source.getAmount() : BigDecimal.ZERO);
        destination.setDescription(source.getDescription());
    }

    public void fromEntity(TransactionEntity source, Transaction destination) {
        destination.setId(source.getId());
        destination.setAmount(source.getAmount());
        destination.setDescription(source.getDescription());
        destination.setCreatedAt(source.getCreatedAt());
        if (source.getTransactionType() != null) {
            destination.setType(TransactionType.valueOf(source.getTransactionType().getCode()));
        }
    }
}
