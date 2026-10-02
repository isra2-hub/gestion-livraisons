package com.fsb.projet1.controllers;

import com.fsb.projet1.dto.requestes.EvaluationRequest;
import com.fsb.projet1.entity.Evaluation;
import com.fsb.projet1.services.EvaluationService;
import com.fsb.projet1.services.UserService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/evaluations")
public class EvaluationController {

    private final EvaluationService evaluationService;
    private final UserService userService;

    public EvaluationController(
            EvaluationService evaluationService,
            UserService userService) {

        this.evaluationService = evaluationService;
        this.userService = userService;
    }

    @PostMapping("/{orderId}")
    public ResponseEntity<Evaluation> ajouterEvaluation(
            @PathVariable Long orderId,
            @RequestBody EvaluationRequest request,
            Authentication authentication) {

        String emailClient = authentication.getName();
        Long clientId = userService.getByEmail(emailClient).getId();

        Evaluation evaluation =
                evaluationService.createEvaluation(
                        orderId,
                clientId,
                        request.getNote(),
                request.getCommentaire()
                );

        return ResponseEntity.ok(evaluation);
    }
@GetMapping("/livreur/{livreurId}")
public ResponseEntity<List<Evaluation>> getEvaluationsByLivreur(
        @PathVariable Long livreurId) {

    List<Evaluation> evaluations =
            evaluationService.getEvaluationByLivreur(livreurId);

    return ResponseEntity.ok(evaluations);
}

}