package com.fsb.projet1.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fsb.projet1.entity.Evaluation;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> 
{ // Vérifier si une commande a déjà été évaluée 
 boolean existsByOrderId(Long orderId);
  // Récupérer l'évaluation d'une commande 
   Optional<Evaluation> findByOrderId(Long orderId);  
       List<Evaluation> findByLivreurId(Long livreurId);
  
}
