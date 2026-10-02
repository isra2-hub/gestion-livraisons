package com.fsb.projet1.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.entity.Paiment;
import com.fsb.projet1.repository.PayementRepository;
import com.fsb.projet1.services.PaiementService;

@RestController
@RequestMapping("/payements")
public class PaimentController {

    private final PaiementService paiementService;
    private final PayementRepository payementRepository;

    public PaimentController(PaiementService paiementService,PayementRepository payementRepository) {
        this.paiementService = paiementService;
        this.payementRepository= payementRepository
;    }

    @PostMapping("/{orderId}")
    public ResponseEntity<Paiment> createPayment(
            @PathVariable Long orderId,
            @RequestParam String paymentMethod) {

        Paiment paiement = paiementService.createPayment(
                orderId,
                paymentMethod
        );

        return ResponseEntity.ok(paiement);
    }
    @GetMapping("/order/{orderId}")
public ResponseEntity<Paiment> getPaymentByOrderId(
        @PathVariable Long orderId) {

    Paiment paiement =
            paiementService.getPaymentByOrderId(orderId);

    return ResponseEntity.ok(paiement);
}
@GetMapping("/order/{orderId}/exists")
public ResponseEntity<Boolean> paymentExists(
        @PathVariable Long orderId) {

    return ResponseEntity.ok(
            payementRepository.existsByOrderId(orderId)
    );
}

@PostMapping("/order/{orderId}/receipt")
public ResponseEntity<Void> sendPaymentReceipt(
    @PathVariable Long orderId) {

    paiementService.sendPaymentReceipt(orderId);
    return ResponseEntity.noContent().build();
}
}


