package com.fsb.projet1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.WalletTransaction;

public interface  WalletTransactionRepository  extends JpaRepository<WalletTransaction,Long>{
    //récupère toutes les transactions d'un wallet et trie par date, de la plus récente à la plus ancienne.    
    List<WalletTransaction> findByWalletIdOrderByTransactionDateDesc(
            Long walletId
    );
}
