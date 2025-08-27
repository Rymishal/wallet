package com.privat.wallet.controller;

import com.privat.wallet.dto.WalletDTO;
import com.privat.wallet.services.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/wallet")
public class WalletController {

    private final WalletService walletService;

    @PostMapping
    public WalletDTO create(@RequestBody WalletDTO walletDTO) {
        return walletService.create(walletDTO);
    }
}
