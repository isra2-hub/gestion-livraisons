
package com.fsb.projet1.services;

import com.fsb.projet1.entity.Evaluation;
import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.exceptions.DuplicateException;
import com.fsb.projet1.repository.EvaluationRepository;
import com.fsb.projet1.repository.OrderRepository;
import com.fsb.projet1.repository.UserRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public EvaluationService(
            EvaluationRepository evaluationRepository,
            OrderRepository orderRepository,
            UserRepository userRepository) {

        this.evaluationRepository = evaluationRepository;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public Evaluation createEvaluation(
            Long orderId,
            Long clientId,
            int note,
            String commentaire) {

        // 1. Récupérer la commande
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Commande introuvable"));

        // 2. Vérifier que la commande appartient au client
        if (order.getUser() == null ||
                !order.getUser().getId().equals(clientId)) {

            throw new RuntimeException(
                    "Cette commande n'appartient pas à ce client");
        }

        // 3. Vérifier que la commande est confirmée
        if (order.getStatus() != com.fsb.projet1.entity.OrderStatus.CONFIRMED) {

            throw new RuntimeException(
                    "La commande doit être confirmée avant de l'évaluer");
        }

        // 4. Vérifier qu'il y a un livreur
        if (order.getLivreur() == null) {

            throw new RuntimeException(
                    "Cette commande n'a pas de livreur");
        }

        // 5. Vérifier la note
        if (note < 1 || note > 5) {

            throw new RuntimeException(
                    "La note doit être comprise entre 1 et 5");
        }

        // 6. Vérifier qu'il n'existe pas déjà une évaluation

        if (evaluationRepository.existsByOrderId(orderId)) {
    throw new DuplicateException(
        "Cette commande a déjà été évaluée"
    );
}

        // 7. Récupérer le client
        User client = userRepository.findById(clientId)
                .orElseThrow(() ->
                        new RuntimeException("Client introuvable"));

        // 8. Créer l'évaluation
        Evaluation evaluation = new Evaluation();

        evaluation.setNote(note);
        evaluation.setCommentaire(commentaire);
        evaluation.setClient(client);
        evaluation.setLivreur(order.getLivreur());
        evaluation.setOrder(order);

        // 9. Sauvegarder
        return evaluationRepository.save(evaluation);
    }
    public List<Evaluation> getEvaluationByLivreur(Long livreurId){
        return evaluationRepository.findByLivreurId(livreurId);
    }
}
