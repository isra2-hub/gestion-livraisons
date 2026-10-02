package com.fsb.projet1.repository;

import java.util.List;

import javax.management.relation.Role;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.OrderStatus;
import com.fsb.projet1.entity.User;

public  interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
    List<Order> findByLivreur(User livreur);
    long count();
    long countByStatus(OrderStatus status);
List<Order> findTop5ByOrderByDateDesc();
long countByUserId(Long userId);
long countByLivreurIdAndStatus(Long livreurId, OrderStatus status);
long countByLivreurIdAndStatusIn(
        Long livreurId,
        List<OrderStatus> statuses
);List<Order> findByLivreurId(Long livreurId);

}

