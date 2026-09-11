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
    public OrderStatusService(OrderStatusRepository orderStatusRepository, OrderRepository orderRepository) {
        this.orderStatusRepository = orderStatusRepository;
        this.orderRepository = orderRepository;
    }
    //objectif est kol mnbdlou status yt9yd date w chnw  status
    public OrderStatusHistory addHistory(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));
        OrderStatusHistory history = new OrderStatusHistory();
        history.setOrder(order);
        history.setStatus(status);
        history.setChangedAt(java.time.LocalDateTime.now());
        return orderStatusRepository.save(history);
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
