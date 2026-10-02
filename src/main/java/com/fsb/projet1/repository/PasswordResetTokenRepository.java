package com.fsb.projet1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.PasswordResetToken;
import com.fsb.projet1.entity.User;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken,Long> {
    Optional<PasswordResetToken> findByToken(String token);
    Optional<PasswordResetToken> findByUser(User user);


    
} 