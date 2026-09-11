package com.fsb.projet1.controllers;



import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.fsb.projet1.dto.requestes.UpdateOrderStatusRequest;
import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.services.OrderService;
import com.fsb.projet1.services.UserService;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;

    public OrderController(OrderService orderService, UserService userService) {
        this.orderService = orderService;
        this.userService = userService;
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
    public ResponseEntity<Order> updateOrder(
            @PathVariable Long id,
            @RequestBody Order order) {

        return ResponseEntity.ok(
                orderService.updateOrder(id, order)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }


@PostMapping
public ResponseEntity<Order> createOrder(
        @RequestBody Order order,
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
@PutMapping ("/{orderId}/update-status/{livreurId}")
public ResponseEntity<Order> updateOrderStatus(
        @PathVariable Long orderId,
        @PathVariable Long livreurId,
        @RequestBody  @Valid  UpdateOrderStatusRequest update ,Authentication authentication //يعني الـLivreur عمل login قبل، والـsession تعرف شكون هو.
        ) {
    return ResponseEntity.ok(orderService.updateOrderStatus(
            orderId,
            livreurId,
            update.getStatus()));
}
}
