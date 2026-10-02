package com.fsb.projet1.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.services.AdminService;
import com.fsb.projet1.services.OrderService;
import com.fsb.projet1.services.UserService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final AdminService adminService;
    private final OrderService orderService;

    public AdminController(
            UserService userService,
            AdminService adminService,
            OrderService orderService) {

        this.userService = userService;
        this.adminService = adminService;
        this.orderService = orderService;
    }

    // =====================================
    // UTILISATEURS
    // =====================================

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/users/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody User user) {

        return userService.updateUser(id, user);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    // =====================================
    // DASHBOARD STATISTIQUES
    // =====================================

    @GetMapping("/dashboard/stats")
    public Map<String, Object> getDashboardStats() {

        return Map.of(
            "totalOrders", adminService.getAllOrders(),
            "pendingOrders", adminService.getPendingOrders(),
            "ordersInDelivery", adminService.getOrdersInDelivery(),
            "deliveredOrders", adminService.getDeliveredOrders(),
"confirmedOrders", adminService.getConfirmedOrders(),
"assignedOrders", adminService.getAssignedOrders(),
            "totalClients", adminService.getTotalClients(),
            "totalLivreurs", adminService.getTotalLivreurs(),
            "totalPayments", adminService.getTotalPayments()
        );
    }

    // =====================================
    // COMMANDES RÉCENTES
    // =====================================

    @GetMapping("/orders/recent")
    public List<Order> getRecentOrders() {
        return adminService.getRecentOrders();
    }

    // =====================================
    // TOUTES LES COMMANDES
    // =====================================

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // =====================================
    // CLIENTS
    // =====================================

    @GetMapping("/clients")
    public List<User> getAllClients() {
        return userService.getAllUsers();
    }
}