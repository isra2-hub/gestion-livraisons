package com.fsb.projet1.controllers;

import com.fsb.projet1.services.WalletTransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.entity.LivreurWallet;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.services.LivreurWalletService;
import com.fsb.projet1.services.UserService;

@RestController 
@RequestMapping("/wallet")
public class LivreurWalletController {
       private final WalletTransactionService walletTransactionService;
       private final LivreurWalletService walletService;
    private final UserService userService;

    public LivreurWalletController(
            LivreurWalletService walletService,
            UserService userService, WalletTransactionService walletTransactionService) {

        this.walletService = walletService;
        this.userService = userService;
        this.walletTransactionService = walletTransactionService;
    }

    @GetMapping("/me")
    public ResponseEntity<LivreurWallet> getMyWallet(
            Authentication authentication) {

        String email = authentication.getName();

        User livreur = userService.getByEmail(email);

        if (!livreur.getRole().name().equals("LIVREUR")) {
            return ResponseEntity.status(403).build();
        }

        LivreurWallet wallet =
                walletService.getWalletByLivreurId(livreur.getId());

        return ResponseEntity.ok(wallet);
    }
    @GetMapping("/transactions")
public ResponseEntity<?> getMyTransactions(
        Authentication authentication) {

    String email = authentication.getName();

    User livreur = userService.getByEmail(email);

    if (!livreur.getRole().name().equals("LIVREUR")) {
        return ResponseEntity.status(403).build();
    }

    LivreurWallet wallet =
            walletService.getWalletByLivreurId(
                    livreur.getId()
            );

    return ResponseEntity.ok(
            walletTransactionService.getTransactions(
                    wallet.getId()
            )
    );
}
}
