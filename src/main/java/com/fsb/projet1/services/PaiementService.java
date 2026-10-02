package com.fsb.projet1.services;

import org.springframework.stereotype.Service;

import com.fsb.projet1.entity.LivreurWallet;
import com.fsb.projet1.entity.Order;
import com.fsb.projet1.entity.OrderStatus;
import com.fsb.projet1.entity.Paiment;
import com.fsb.projet1.entity.PaymentStatus;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.repository.OrderRepository;
import com.fsb.projet1.repository.PayementRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaiementService {

    private final PayementRepository payementRepository;
    private final OrderRepository orderRepository;
    private final UserService userService;
private final LivreurWalletService livreurWalletService;
private final WalletTransactionService walletTransactionService;
    public PaiementService(
            PayementRepository payementRepository,
            OrderRepository orderRepository,
        UserService userService,
        LivreurWalletService livreurWalletService,
        WalletTransactionService walletTransactionService

        ) {

        this.payementRepository = payementRepository;
        this.orderRepository = orderRepository;
        this.userService =userService;
        this.livreurWalletService=livreurWalletService;
        this.walletTransactionService=walletTransactionService;
    }

   public Paiment createPayment(
        Long orderId,
        String paymentMethod) {

    Order order = orderRepository.findById(orderId)
            .orElseThrow(() ->
                    new RuntimeException("Commande introuvable"));

    // Vérifier que la commande est confirmée
    if (order.getStatus() != OrderStatus.CONFIRMED) {
        throw new RuntimeException(
                "Le paiement est possible uniquement pour une commande confirmée."
        );
    }

    // Vérifier si déjà payée
    if (payementRepository.existsByOrderId(orderId)) {
        throw new RuntimeException(
                "Cette commande possède déjà un paiement."
        );
    }

    // Le montant vient du backend
    double amount = order.getDeliveryFee();

    Paiment paiement = new Paiment();

    paiement.setAmount(amount);
    paiement.setStatus(PaymentStatus.PAID);
    paiement.setPaymentMethod(paymentMethod);
    paiement.setPaymentDate(LocalDateTime.now());
    paiement.setOrder(order);

        // Enregistrer le paiement
    Paiment savedPayment = payementRepository.save(paiement);
User livreur = order.getLivreur();

if (livreur == null) {
    throw new RuntimeException(
            "Aucun livreur n'est associé à cette commande."
    );
}

livreurWalletService.addMoney(
        livreur.getId(),
        savedPayment.getAmount()
);
    // Récupérer l'email du client
    String clientEmail = order.getUser().getEmail();

        System.out.println("========== PAIEMENT ==========");
        System.out.println("Order ID : " + order.getId());
        System.out.println("Delivery Fee : " + order.getDeliveryFee());
        System.out.println("Saved Payment Amount : " + savedPayment.getAmount());
        System.out.println("Email : " + clientEmail);
        System.out.println("==============================");

    // Envoyer le reçu
    userService.sendPaymentReceiptEmail(
            clientEmail,
            order.getId(),
            savedPayment.getAmount(),
            savedPayment.getPaymentMethod(),
            savedPayment.getPaymentDate()
        );
        LivreurWallet wallet =
                livreurWalletService.getWalletByLivreurId(
                        livreur.getId()
                );

        walletTransactionService.createTransaction(
                wallet,
                savedPayment
        );

        return savedPayment;
}

public Paiment getPaymentByOrderId(Long orderId) {

    return payementRepository.findByOrderId(orderId)
            .orElseThrow(() ->
                    new RuntimeException(
                            "Aucun paiement pour cette commande"
                    )
            );
}

public void sendPaymentReceipt(Long orderId) {
        Paiment payment = getPaymentByOrderId(orderId);
        Order order = payment.getOrder();

        userService.sendPaymentReceiptEmail(
                        order.getUser().getEmail(),
                        orderId,
                        payment.getAmount(),
                        payment.getPaymentMethod(),
                        payment.getPaymentDate()
        );
}
public List<Paiment> getPaymentsByLivreurId(Long livreurId) {

    return payementRepository.findByOrder_Livreur_Id(livreurId);
}
}

