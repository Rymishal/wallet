package com.privat.wallet.repository;

import com.privat.wallet.bo.TransactionType;
import com.privat.wallet.entities.TransactionTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionTypeRepository extends JpaRepository<TransactionTypeEntity, Long> {
    TransactionType findByCode(String code);
}
