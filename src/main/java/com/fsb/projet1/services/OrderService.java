package com.fsb.projet1.services;

import org.springframework.stereotype.Service;
import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.OrderStatus;
import com.fsb.projet1.entity.Role;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.repository.OrderRepository;
import com.fsb.projet1.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final OrderStatusService orderStatusService;
    public OrderService(OrderRepository orderRepository, UserRepository userRepository, OrderStatusService orderStatusService) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.orderStatusService = orderStatusService;
    }

    // CREATE
    public Order createOrder(Order order) {
        order.setDate(LocalDateTime.now());
    order.setStatus(OrderStatus.PENDING);

        return orderRepository.save(order);
    }

    // READ ALL
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // READ ONE
    public Order getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found")
                );
    }

    // UPDATE
    public Order updateOrder(Long id, Order newOrder) {

        Order order = getOrderById(id);

        order.setProduct(newOrder.getProduct());
        order.setQuantity(newOrder.getQuantity());
        order.setPickupLocation(newOrder.getPickupLocation());
        order.setDeliveryAddress(newOrder.getDeliveryAddress());

        return orderRepository.save(order);
    }

    // DELETE
    public void deleteOrder(Long id) {

        Order order = getOrderById(id);

        orderRepository.delete(order);
    }
    public List<Order> getOrdersByUser(User user) {
    return orderRepository.findByUser(user);
}
//admin ybdl user l livreur
public Order assignLivreur(Long orderId, Long livreurId) {

    Order order = orderRepository.findById(orderId)
            .orElseThrow(() ->
                    new RuntimeException("Order not found"));

    User livreur = userRepository.findById(livreurId)
            .orElseThrow(() ->
                    new RuntimeException("Livreur not found"));

    if (livreur.getRole() != Role.LIVREUR) {
        throw new RuntimeException("User is not a livreur");
    }

    order.setLivreur(livreur);
    order.setStatus(OrderStatus.ASSIGNED);

    return orderRepository.save(order);
}
public List<Order> getOrderByLivreur(User livreur) {
    return orderRepository.findByLivreur(livreur);
}
public Order updateOrderStatus(Long orderId,Long livreurId,OrderStatus newStatus){
    Order order=orderRepository.findById(orderId).orElseThrow(()-> new RuntimeException("user not found"));
    User livreur=userRepository.findById(livreurId).orElseThrow(()-> new RuntimeException("livreur not found"));
    if(livreur.getRole()!=Role.LIVREUR){
        throw new RuntimeException("User is not a livreur");
    }
    if(order.getLivreur()==null||!order.getLivreur().getId().equals(livreur.getId())){
        throw new RuntimeException("This order is not assigned to this livreur");
    }
    if(newStatus==OrderStatus.IN_DELIVERY){
        if(order.getStatus()!=OrderStatus.ASSIGNED){
            throw new RuntimeException("Order must be in ASSIGNED status to be set to IN_DELIVERY");
        }
    
    }
    if(newStatus==OrderStatus.DELIVERED){
        if(order.getStatus()!=OrderStatus.IN_DELIVERY){
            throw new RuntimeException("Order must be in IN_DELIVERY status to be set to DELIVERED");
        }
    }
    order.setStatus(newStatus);
    orderStatusService.addHistory(orderId, newStatus);

    return orderRepository.save(order);
}
//compte les nb du commande du chaque user
public long countOrdersByUser(User user) {
    return orderRepository.countByUserId(user.getId());
}
public List<Order> getCommandesLivreur(Long livreurId){
    return orderRepository.findByLivreurId(livreurId);
}
public Order confirmOrder(Long orderId, Long clientId) {

    // 1. Chercher la commande
    Order order = orderRepository.findById(orderId)
            .orElseThrow(() ->
                    new RuntimeException("Commande introuvable"));

    // 2. Vérifier que la commande appartient bien au client
    if (order.getUser() == null ||
        !order.getUser().getId().equals(clientId)) {

        throw new RuntimeException(
                "Cette commande n'appartient pas à ce client");
    }

    // 3. Vérifier que le livreur a déjà déclaré la commande comme livrée
    if (order.getStatus() != OrderStatus.DELIVERED) {

        throw new RuntimeException(
                "La commande doit être livrée avant confirmation");
    }

    // 4. Changer le statut
    order.setStatus(OrderStatus.CONFIRMED);

    // 5. Enregistrer l'historique
    orderStatusService.addHistory(
            orderId,
            OrderStatus.CONFIRMED
    );

    // 6. Sauvegarder
    return orderRepository.save(order);
}
public long countByLivreurIdAndStatus(Long livreurId, OrderStatus status) {
    return orderRepository.countByLivreurIdAndStatus(livreurId, status);
}
public long countDeliveredOrders(Long livreurId) {

    return orderRepository.countByLivreurIdAndStatusIn(
            livreurId,
            List.of(
                    OrderStatus.DELIVERED,
                    OrderStatus.CONFIRMED
            )
    );
}
}
