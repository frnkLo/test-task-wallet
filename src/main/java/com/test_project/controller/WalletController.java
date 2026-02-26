package com.test_project.controller;



import com.test_project.repository.WalletRepository;
import com.test_project.service.Wallet;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletRepository walletRepository;

    public WalletController(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @PostMapping("/wallet")
    public ResponseEntity<?> updateWallet(@Valid @RequestBody WalletRequest request) {
        BigDecimal amount = request.getOperationType().equals("DEPOSIT")
                ? request.getAmount()
                : request.getAmount().negate();


        Wallet wallet = walletRepository.findById(request.getValletId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        if (wallet.getBalance().add(amount).compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Insufficient funds"); // Уйдет в 400 Bad Request
        }

        walletRepository.updateBalance(request.getValletId(), amount);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/wallets/{uuid}")
    public ResponseEntity<?> getBalance(@PathVariable UUID uuid) {
        Wallet wallet = walletRepository.findById(uuid)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
        return ResponseEntity.ok(Map.of("balance", wallet.getBalance()));
    }
}



