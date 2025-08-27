package com.privat.wallet.services;

import com.privat.wallet.bo.Wallet;
import com.privat.wallet.converters.WalletConverter;
import com.privat.wallet.dto.WalletDTO;
import com.privat.wallet.entities.WalletEntity;
import com.privat.wallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;

    private final WalletConverter walletConverter;

    public WalletDTO create(WalletDTO walletDTO) {
        Wallet wallet = new Wallet();
        walletConverter.fromDTO(walletDTO, wallet);
        WalletEntity walletEntity = new WalletEntity();
        walletConverter.toEntity(wallet, walletEntity);
        WalletEntity resultWalletEntity = walletRepository.save(walletEntity);
        Wallet resultWallet = new Wallet();
        walletConverter.fromEntity(resultWalletEntity, resultWallet);
        WalletDTO resultWalletDTO = new WalletDTO();
        walletConverter.toDTO(resultWallet, resultWalletDTO);
        return resultWalletDTO;
    }
}
