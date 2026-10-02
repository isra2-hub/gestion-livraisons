package com.fsb.projet1.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
@Entity 
@Table (name = "wallet_transactions")
public class WalletTransaction {
     @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Montant gagné par le livreur
    private double amount;

    // Date du gain
    private LocalDateTime transactionDate;

    // Wallet concerné
    @ManyToOne
    @JoinColumn(name = "wallet_id")
    private LivreurWallet wallet;

    // Paiement à l'origine du gain
    @OneToOne
    @JoinColumn(name = "payment_id", unique = true)
    private Paiment payment;

    public WalletTransaction() {
    }

    public Long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public LivreurWallet getWallet() {
        return wallet;
    }

    public void setWallet(LivreurWallet wallet) {
        this.wallet = wallet;
    }

    public Paiment getPayment() {
        return payment;
    }

    public void setPayment(Paiment payment) {
        this.payment = payment;
    }
}
