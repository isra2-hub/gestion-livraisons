package com.fsb.projet1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.Paiment;
import java.util.List;
import java.util.Optional;


public interface PayementRepository extends JpaRepository<Paiment,Long> {
    //commande payé ou non
    boolean existsByOrderId(Long orderId);

    Optional<Paiment> findByOrderId(Long orderId);
    //donne-moi tous les paiements des commandes affectées au livreur 39. 
    List<Paiment> findByOrder_Livreur_Id(Long livreurId);

}
