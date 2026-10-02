package com.fsb.projet1.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fsb.projet1.entity.Notification;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.repository.NotificationRepository;

@Service 
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(
            NotificationRepository notificationRepository) {

        this.notificationRepository = notificationRepository;
    }    
    public Notification createNotification(
            User user,
            String message) {

        Notification notification = new Notification();

        notification.setUser(user);
        notification.setMessage(message);
        notification.setDate(LocalDateTime.now());
        notification.setRead(false);

        return notificationRepository.save(notification);
    }
  public List  <Notification> getMyNotifications(Long userId) {

        return notificationRepository
                .findByUserIdOrderByDateDesc(userId);
    }

  public long getUnreadCount(Long userId) {

        return notificationRepository
                .countByUserIdAndReadFalse(userId);
    }
      public Notification markAsRead(Long notificationId) {

        Notification notification = notificationRepository
                .findById(notificationId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Notification introuvable"
                        ));

        notification.setRead(true);

        return notificationRepository.save(notification);
    }
       public void markAllAsRead(Long userId) {

        List<Notification> notifications =
                notificationRepository
                        .findByUserIdOrderByDateDesc(userId);

        for (Notification notification : notifications) {
            notification.setRead(true);
        }

        notificationRepository.saveAll(notifications);
    }
}

