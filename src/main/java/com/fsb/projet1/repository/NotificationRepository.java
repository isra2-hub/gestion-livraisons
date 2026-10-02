package com.fsb.projet1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
        // Récupérer les notifications d'un utilisateur
    // de la plus récente à la plus ancienne
    List<Notification> findByUserIdOrderByDateDesc(Long userId);
        long countByUserIdAndReadFalse(Long userId);

}
