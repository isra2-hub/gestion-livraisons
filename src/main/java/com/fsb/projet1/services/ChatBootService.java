package com.fsb.projet1.services;

import org.springframework.stereotype.Service;

@Service 
public class ChatBootService {
    public String getReponses(String message){
         if (message == null || message.trim().isEmpty()) {
            return "Veuillez écrire un message.";
        }

        // Transformer le message en minuscules
        String text = message.toLowerCase().trim();
        if(text.contains("bonjour")||text.contains("salut")||text.contains("hello")){
            return "Bonjour 👋 Bienvenue sur Wassel !";}
        else if(text.contains("comment ça va")||text.contains("ça va")){
            return "Je vais bien, merci! Et vous?";
    }
    if (text.contains("payer")
                || text.contains("paiement")
                || text.contains("payement")) {

            return "Vous pouvez payer votre commande par CASH ou CARD.";
        }
        if (text.contains("livraison")
                || text.contains("frais")
                || text.contains("prix")) {

            return "Les frais de livraison sont de 8 DT.";
        }
           if (text.contains("commande")
                || text.contains("suivre")
                || text.contains("statut")) {

            return "Vous pouvez suivre votre commande depuis la page Mes commandes.";
        }
if (text.contains("aide")
                || text.contains("help")) {

            return "Je peux vous aider concernant les commandes, les paiements et la livraison.";
        }

        // =====================================
        // REMERCIEMENT
        // =====================================

        if (text.contains("merci")) {

            return "Avec plaisir 😊";
        }
                return "Désolé, je n'ai pas compris votre question. Essayez de demander quelque chose concernant une commande, un paiement ou la livraison.";
    }
}
