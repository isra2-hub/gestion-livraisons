package com.fsb.projet1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.LivreurWallet;

public interface LivreurWalletRepository
        extends JpaRepository<LivreurWallet, Long> {

    Optional<LivreurWallet> findByLivreurId(Long livreurId);
}