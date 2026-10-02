package com.fsb.projet1.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table (name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

  @NotBlank(message = "Product is required")
private String product;

@Min(value = 1, message = "Quantity must be at least 1")
private int quantity;

@NotBlank(message = "Pickup location is required")
private String pickupLocation;

@NotBlank(message = "Delivery address is required")
private String deliveryAddress;


    private LocalDateTime date;
private double deliveryFee = 8.0;

    @Enumerated(EnumType.STRING)
private OrderStatus status;
@ManyToOne 
    @JoinColumn (name = "user_id")
    private User user;
    public Order() {
    }
@ManyToOne
@JoinColumn(name = "livreur_id")
private User livreur;
public User getLivreur() {
    return livreur;
}
public void setLivreur(User livreur) {
    this.livreur = livreur;         }
    public Long getId() {
        return id;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
public OrderStatus getStatus() {
        return status;
    }
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }


public double getDeliveryFee() {
    return deliveryFee;
}

public void setDeliveryFee(double deliveryFee) {
    this.deliveryFee = deliveryFee;
}
}