package com.fsb.projet1.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fsb.projet1.entity.LivreurWallet;
import com.fsb.projet1.entity.Paiment;
import com.fsb.projet1.entity.WalletTransaction;
import com.fsb.projet1.repository.WalletTransactionRepository;

@Service 
public class WalletTransactionService {
       private final WalletTransactionRepository transactionRepository;

    public WalletTransactionService(
            WalletTransactionRepository transactionRepository) {

        this.transactionRepository = transactionRepository;
    }

    // Créer une transaction pour un paiement
    public WalletTransaction createTransaction(
            LivreurWallet wallet,
            Paiment payment) {

        // Éviter de créer deux transactions
        // pour le même paiement
        if (payment.getId() != null &&
                transactionRepository
                        .findAll()
                        .stream()
                        .anyMatch(t ->
                                t.getPayment() != null &&
                                t.getPayment().getId()
                                        .equals(payment.getId()))) {

            throw new RuntimeException(
                    "Une transaction existe déjà pour ce paiement."
            );
        }

        WalletTransaction transaction =
                new WalletTransaction();

        transaction.setAmount(payment.getAmount());
        transaction.setTransactionDate(
                LocalDateTime.now()
        );
        transaction.setWallet(wallet);
        transaction.setPayment(payment);

        return transactionRepository.save(transaction);
    }

    // Récupérer l'historique d'un wallet
    public List<WalletTransaction> getTransactions(
            Long walletId) {

        return transactionRepository
                .findByWalletIdOrderByTransactionDateDesc(
                        walletId
                );
    }
}
