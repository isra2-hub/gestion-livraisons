package com.fsb.projet1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.User;

public  interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
    List<Order> findByLivreur(User livreur);
}
