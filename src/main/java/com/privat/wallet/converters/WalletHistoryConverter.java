package com.privat.wallet.converters;

import com.privat.wallet.bo.WalletHistory;
import com.privat.wallet.dto.WalletHistoryDTO;
import com.privat.wallet.entities.WalletHistoryEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WalletHistoryConverter {
    public void toDTO(WalletHistory source, WalletHistoryDTO destination) {
        destination.setId(source.getId());
        destination.setBalance(source.getBalance());
        destination.setChangeTime(source.getChangeTime());
    }

    public void fromDTO(WalletHistoryDTO source, WalletHistory destination) {
        destination.setId(source.getId());
        destination.setBalance(source.getBalance());
        destination.setChangeTime(source.getChangeTime());
    }

    public void toEntity(WalletHistory source, WalletHistoryEntity destination) {
        destination.setId(source.getId());
        destination.setBalance(source.getBalance());
        destination.setChangeTime(source.getChangeTime());
    }

    public void fromEntity(WalletHistoryEntity source, WalletHistory destination) {
        destination.setId(source.getId());
        destination.setBalance(source.getBalance());
        destination.setChangeTime(source.getChangeTime());
    }
}
