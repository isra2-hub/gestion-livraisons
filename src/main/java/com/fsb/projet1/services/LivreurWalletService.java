package com.fsb.projet1.services;

import org.springframework.stereotype.Service;

import com.fsb.projet1.entity.LivreurWallet;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.repository.LivreurWalletRepository;
import com.fsb.projet1.repository.UserRepository;

@Service 
public class LivreurWalletService {
     private final LivreurWalletRepository walletRepository;
    private final UserRepository userRepository;

    public LivreurWalletService(
            LivreurWalletRepository walletRepository,
            UserRepository userRepository) {

        this.walletRepository = walletRepository;
        this.userRepository = userRepository;
    }

    // Créer un wallet pour un livreur
    public LivreurWallet createWallet(Long livreurId) {

        User livreur = userRepository.findById(livreurId)
                .orElseThrow(() ->
                        new RuntimeException("Livreur introuvable"));

        if (!livreur.getRole().name().equals("LIVREUR")) {
            throw new RuntimeException(
                    "Cet utilisateur n'est pas un livreur");
        }

        if (walletRepository.findByLivreurId(livreurId).isPresent()) {
            throw new RuntimeException(
                    "Ce livreur possède déjà un wallet");
        }

        LivreurWallet wallet = new LivreurWallet();

        wallet.setLivreur(livreur);
        wallet.setBalance(0.0);

        return walletRepository.save(wallet);
    }

    // Récupérer le wallet d'un livreur
    public LivreurWallet getWalletByLivreurId(Long livreurId) {

        return walletRepository.findByLivreurId(livreurId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Wallet du livreur introuvable"));
    }

    // Ajouter de l'argent au wallet
    public LivreurWallet addMoney(
            Long livreurId,
            double amount) {

        if (amount <= 0) {
            throw new RuntimeException(
                    "Le montant doit être supérieur à 0");
        }

        LivreurWallet wallet =
                getWalletByLivreurId(livreurId);

        wallet.setBalance(
                wallet.getBalance() + amount
        );

        return walletRepository.save(wallet);
    }
}
