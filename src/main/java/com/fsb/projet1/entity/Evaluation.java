package com.fsb.projet1.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "evaluations")
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Note donnée par le client : de 1 à 5
    private int note;

    // Commentaire du client
    @Column(length = 500)
    private String commentaire;

    // Le client qui donne l'évaluation
    @ManyToOne
    @JoinColumn(name = "client_id")
    private User client;

    // Le livreur évalué
    @ManyToOne
    @JoinColumn(name = "livreur_id")
    private User livreur;

    // La commande concernée
    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;


    // Constructeur vide obligatoire pour JPA
    public Evaluation() {
    }


    // Getters et Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getNote() {
        return note;
    }

    public void setNote(int note) {
        this.note = note;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public User getClient() {
        return client;
    }

    public void setClient(User client) {
        this.client = client;
    }

    public User getLivreur() {
        return livreur;
    }

    public void setLivreur(User livreur) {
        this.livreur = livreur;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}

