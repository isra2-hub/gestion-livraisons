 package com.fsb.projet1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.OrderStatus;
import com.fsb.projet1.entity.OrderStatusHistory;

public interface OrderStatusRepository extends JpaRepository<OrderStatusHistory, Long> {
  List<OrderStatusHistory> findByOrder(Order order);
  //trier les status selon la date de modification
      List<OrderStatusHistory> findByOrderOrderByChangedAtAsc(Order order);


}