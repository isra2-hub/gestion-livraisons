package com.fsb.projet1.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.OrderStatus;
import com.fsb.projet1.entity.PaymentStatus;
import com.fsb.projet1.entity.Role;
import com.fsb.projet1.repository.OrderRepository;
import com.fsb.projet1.repository.PayementRepository;
import com.fsb.projet1.repository.UserRepository;

@Service
public class AdminService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final PayementRepository payementRepository;

    public AdminService(OrderRepository orderRepository, UserRepository userRepository, PayementRepository payementRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.payementRepository = payementRepository;
    }
 public long getAllOrders() {
        return orderRepository.count();
    }

    public long getPendingOrders() {
        return orderRepository.countByStatus(OrderStatus.PENDING);
    }

    public long getOrdersInDelivery() {
        return orderRepository.countByStatus(OrderStatus.IN_DELIVERY);
    }

    public long getDeliveredOrders() {
        return orderRepository.countByStatus(OrderStatus.DELIVERED);
    }

    // =====================================
    // CLIENTS
    // =====================================

    public long getTotalClients() {
        return userRepository.countByRole(Role.USER);
    }

    // =====================================
    // LIVREURS
    // =====================================

    public long getTotalLivreurs() {
        return userRepository.countByRole(Role.LIVREUR);
    }

    // =====================================
    // PAIEMENTS
    // =====================================
public long getConfirmedOrders() {
    return orderRepository.countByStatus(OrderStatus.CONFIRMED);
}

public long getAssignedOrders() {
    return orderRepository.countByStatus(OrderStatus.ASSIGNED);
}
    public double getTotalPayments() {

        return payementRepository.findAll()
                .stream()
                .filter(p -> p.getStatus() == PaymentStatus.PAID)
            .mapToDouble(payment -> payment.getAmount())
                .sum();
    }

    // =====================================
    // COMMANDES RÉCENTES
    // =====================================

    public List<Order> getRecentOrders() {

        return orderRepository.findTop5ByOrderByDateDesc();
    }

}
