package com.fsb.projet1.controllers;



import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.fsb.projet1.dto.requestes.UpdateOrderStatusRequest;
import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.OrderStatus;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.repository.OrderRepository;
import com.fsb.projet1.services.OrderService;
import com.fsb.projet1.services.UserService;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;
    private final OrderRepository orderRepository;

    public OrderController(OrderService orderService, UserService userService,
        OrderRepository orderRepository
) {
        this.orderService = orderService;
        this.userService = userService;
        this.orderRepository=orderRepository;
    }

    // CREATE


    // READ ALL
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    // UPDATE
 @PutMapping("/{id}")
public ResponseEntity<?> updateOrder(
        @PathVariable Long id,
        @RequestBody Order orderDetails) {

    Order order = orderRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Commande introuvable"));

    if (order.getStatus() == OrderStatus.IN_DELIVERY ||order.getStatus() == OrderStatus.DELIVERED||order.getStatus() == OrderStatus.CONFIRMED) {
        return ResponseEntity
                .status(409)
                .body("Impossible de modifier une commande en livraison.");
    }

    order.setProduct(orderDetails.getProduct());
    order.setQuantity(orderDetails.getQuantity());
    order.setPickupLocation(orderDetails.getPickupLocation());
    order.setDeliveryAddress(orderDetails.getDeliveryAddress());

    Order updatedOrder = orderRepository.save(order);

    return ResponseEntity.ok(updatedOrder);
}
    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }


@PostMapping
public ResponseEntity<Order> createOrder(
    @RequestBody @Valid Order order,
        Authentication authentication) {

    String email = authentication.getName();

    User user = userService.getByEmail(email);

    order.setUser(user);

    return ResponseEntity.ok(orderService.createOrder(order));

}
@GetMapping ("my-orders")
public ResponseEntity<List<Order>> getMyOrders(Authentication authentication) {
    String email=authentication.getName();
    User user= userService.getByEmail(email);
    List<Order> orders = orderService.getOrdersByUser(user);

    return ResponseEntity.ok(orders);
}
@PutMapping ("/{orderId}/assign-livreur/{livreurId}")
public ResponseEntity<Order> assignLivreur(
        @PathVariable Long orderId,
        @PathVariable Long livreurId) {
    return ResponseEntity.ok(orderService.assignLivreur(orderId, livreurId));
}
@GetMapping ("/livreur-orders")
public ResponseEntity<List<Order>> getOrderByLivreur(Authentication authentication) {
    String email=authentication.getName();
    User livreur= userService.getByEmail(email);
    List<Order> orders = orderService.getOrderByLivreur(livreur);

    return ResponseEntity.ok(orders);
}
@PutMapping("/{orderId}/update-status/{livreurId}")
public ResponseEntity<Order> updateOrderStatus(
        @PathVariable Long orderId,
        @PathVariable Long livreurId,
        @RequestBody @Valid UpdateOrderStatusRequest update,
        Authentication authentication
) {
    return ResponseEntity.ok(
            orderService.updateOrderStatus(
                    orderId,
                    livreurId,
                    update.getStatus()
            )
    );
}
@GetMapping("/livreur/{livreurId}")
public ResponseEntity<List<Order>> getCommandesLivreur(
        @PathVariable Long livreurId) {

    return ResponseEntity.ok(
            orderService.getCommandesLivreur(livreurId)
    );
}
@PutMapping("/{orderId}/confirm")
public ResponseEntity<Order> confirmOrder(
        @PathVariable Long orderId,
        Authentication authentication) {

    // Récupérer l'email du client connecté
    String email = authentication.getName();

    // Récupérer le client depuis la base de données
    User client = userService.getByEmail(email);

    // Confirmer la commande
    Order order = orderService.confirmOrder(
            orderId,
            client.getId()
    );

    return ResponseEntity.ok(order);
}
@GetMapping("/livreur/{livreurId}/delivered-count")
public ResponseEntity<Long> getDeliveredCount(
        @PathVariable Long livreurId) {

    return ResponseEntity.ok(
            orderService.countByLivreurIdAndStatus(livreurId, OrderStatus.DELIVERED)
    );
}
}
