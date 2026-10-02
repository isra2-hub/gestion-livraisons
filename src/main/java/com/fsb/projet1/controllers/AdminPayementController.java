package com.fsb.projet1.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.entity.Paiment;
import com.fsb.projet1.services.PaiementService;

@RestController 
@RequestMapping ("/admin/livreurs")
public class AdminPayementController {
      private final PaiementService paiementService;

    public AdminPayementController(PaiementService paiementService) {
        this.paiementService = paiementService;
    }

    @GetMapping("/{livreurId}/payments")
    public ResponseEntity<List<Paiment>> getPaymentsByLivreur(
            @PathVariable Long livreurId) {

        List<Paiment> payments =
                paiementService.getPaymentsByLivreurId(livreurId);

        return ResponseEntity.ok(payments);
    }
}
