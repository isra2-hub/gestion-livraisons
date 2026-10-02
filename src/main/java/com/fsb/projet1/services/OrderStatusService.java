package com.fsb.projet1.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.OrderStatus;
import com.fsb.projet1.entity.OrderStatusHistory;
import com.fsb.projet1.repository.OrderRepository;
import com.fsb.projet1.repository.OrderStatusRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class OrderStatusService {
    private final OrderStatusRepository orderStatusRepository;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;
    public OrderStatusService(OrderStatusRepository orderStatusRepository, OrderRepository orderRepository, NotificationService notificationService) {
        this.orderStatusRepository = orderStatusRepository;
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }
    //objectif est kol mnbdlou status yt9yd date w chnw  status
    public OrderStatusHistory addHistory(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));
        OrderStatusHistory history = new OrderStatusHistory();
        history.setOrder(order);
        history.setStatus(status);
        history.setChangedAt(java.time.LocalDateTime.now());

    OrderStatusHistory savedHistory =
            orderStatusRepository.save(history);        String message="";
            switch (status) {

        case CONFIRMED:
            message = "Votre commande #" + orderId
                    + " a été confirmée.";
            break;

        case ASSIGNED:
            message = "Un livreur a été affecté à votre commande #"
                    + orderId + ".";
            break;

        case IN_DELIVERY:
            message = "Votre commande #" + orderId
                    + " est maintenant en cours de livraison.";
            break;

        case DELIVERED:
            message = "Votre commande #" + orderId
                    + " a été livrée avec succès.";
            break;

        default:
            message = "Le statut de votre commande #"
                    + orderId
                    + " a changé en : "
                    + status;
    }

   if (order.getUser() != null) {

        notificationService.createNotification(
                order.getUser(),
                message
        );
    }

        return savedHistory;
    }
    public List<OrderStatusHistory> getOrderStatusHistory(Long orderId) {
          Order order = orderRepository.findById(orderId)
              .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));
      return orderStatusRepository.findByOrder(order);
    }
    //affichage d'un resultat trié selon la date de modification
public List<OrderStatusHistory> getOrderStatusHistorySorted(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));
        return orderStatusRepository.findByOrderOrderByChangedAtAsc(order);
    }
    
}
