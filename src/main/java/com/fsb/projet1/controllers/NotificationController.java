package com.fsb.projet1.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.entity.Notification;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.services.NotificationService;
import com.fsb.projet1.services.UserService;

@RestController 
@RequestMapping ("/notifications")
public class NotificationController {
     private final NotificationService notificationService;
    private final UserService userService;

    public NotificationController(
            NotificationService notificationService,
            UserService userService) {

        this.notificationService = notificationService;
        this.userService = userService;
    }
    //get les notifications de l'utilisateur connecté
    @GetMapping("/me")
    public ResponseEntity<List<Notification>> getMyNotifications(
            Authentication authentication) {

        String email = authentication.getName();

        User user = userService.getByEmail(email);

        return ResponseEntity.ok(
                notificationService.getMyNotifications(user.getId())
        );
    }
    //get le nombre de notifications non lues de l'utilisateur connecté
  @GetMapping("/unread-count")
    public ResponseEntity<Long> getUnreadCount(
            Authentication authentication) {

        String email = authentication.getName();

        User user = userService.getByEmail(email);

        return ResponseEntity.ok(
                notificationService.getUnreadCount(user.getId())
        );
    }
    //marquer une notification comme lue
    @PutMapping("/{id}/read")
    public ResponseEntity<Notification> markAsRead(
            @PathVariable Long id) {

        Notification notification =
                notificationService.markAsRead(id);

        return ResponseEntity.ok(notification);
    }
    //marquer toutes les notifications comme lues pour l'utilisateur connecté
      @PutMapping("/read-all")
    public ResponseEntity<Void> markAllAsRead(
            Authentication authentication) {

        String email = authentication.getName();

        User user = userService.getByEmail(email);

        notificationService.markAllAsRead(user.getId());

        return ResponseEntity.ok().build();
    }
}
