package com.fsb.projet1.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.entity.OrderStatusHistory;
import com.fsb.projet1.services.OrderStatusService;

@RestController 
@RequestMapping ("/orders")
public class OrderStatusHistoryController {
    private final OrderStatusService orderStatusService;

    public OrderStatusHistoryController(OrderStatusService orderStatusService) {
        this.orderStatusService = orderStatusService;
    }
    @GetMapping ("/history/{orderId}")
    public List<OrderStatusHistory> getOrderStatusHistory(@PathVariable Long orderId) {
        return orderStatusService.getOrderStatusHistory(orderId);
}
@GetMapping ("/history/sorted/{orderId}")
    public List<OrderStatusHistory> getOrderStatusHistorySorted(@PathVariable Long orderId) {
        return orderStatusService.getOrderStatusHistorySorted(orderId);
    }
}
