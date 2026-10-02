import {
  ChangeDetectorRef,
  Component,
  Inject,
  PLATFORM_ID
} from '@angular/core';

import { OrdersService } from '../../services/orders.service';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Payment } from '../../services/payment';
import { Observable } from 'rxjs/internal/Observable';

@Component({
  selector: 'app-orders',
  imports: [
    CommonModule,
    RouterLink,
    FormsModule
  ],
  styleUrl: './orders.css',
  templateUrl: './orders.html',
})
export class Orders {

  // ==========================================
  // VARIABLES
  // ==========================================

  // Liste des commandes
  orders: any[] = [];

  // Commande sélectionnée
  selectedOrder: any = null;

  // Mode modification
  editMode = false;

  // Évaluation
  evaluationNote: number = 5;
  evaluationCommentaire: string = '';

  // Liste des commandes déjà évaluées
  evaluatedOrders: number[] = [];


  // ==========================================
  // CONSTRUCTEUR
  // ==========================================

  constructor(
    private OrdersService: OrdersService,
    private router: Router,

    @Inject(PLATFORM_ID)
    private platformId: Object,

    // Actualiser l'affichage
    private cdr: ChangeDetectorRef,

    // Service paiement
    private paymentService: Payment

  ) {}


  // ==========================================
  // INITIALISATION
  // ==========================================

  ngOnInit(): void {

    // Vérifier qu'on est dans le navigateur
    if (isPlatformBrowser(this.platformId)) {

      // Récupérer les évaluations déjà enregistrées
      const saveEvaluation =
        localStorage.getItem('evaluationOrders');

      if (saveEvaluation) {

        this.evaluatedOrders =
          JSON.parse(saveEvaluation);

      }

      // Charger les commandes
      this.loadOrders();
    }
  }


  // ==========================================
  // GET ORDERS
  // ==========================================

loadOrders(): void {

  this.OrdersService.getMyOrders().subscribe({
    next: (data) => {

      this.orders = [...data];

      this.orders.forEach((order) => {

        this.paymentService
          .paymentExists(order.id)
          .subscribe({
            next: (exists) => {
              order.paid = exists;
            },
            error: (error) => {
              console.log('Erreur vérification paiement :', error);
            }
          });

      });

      this.cdr.detectChanges();
    },

    error: (error) => {
      console.log('Erreur chargement commandes :', error);
    }
  });
}

  // ==========================================
  // DELETE ORDER
  // ==========================================

  deleteOrderId(id: number): void {

    this.OrdersService
      .deleteOrder(id)
      .subscribe({

        // Suppression réussie
        next: () => {

          console.log(
            'Order deleted successfully'
          );

          // Supprimer la commande du tableau
          this.orders = this.orders.filter(
            order => order.id !== id
          );

          // Actualiser l'affichage
          this.cdr.detectChanges();
        },

        // Erreur
        error: (error) => {

          console.log(
            'Erreur delete:',
            error
          );

        }

      });
  }


  // ==========================================
  // OUVRIR LE FORMULAIRE EDIT
  // ==========================================

  editOrder(order: any): void {

    // Afficher le formulaire
    this.editMode = true;

    // Faire une copie de la commande
    this.selectedOrder = {
      ...order
    };

    console.log(
      'Order selected:',
      this.selectedOrder
    );

    // Actualiser l'affichage
    this.cdr.detectChanges();
  }


  // ==========================================
  // UPDATE ORDER
  // ==========================================

  updateOrder(
    id: number,
    order: any
  ): void {

    console.log(
      'Order à modifier:',
      order
    );

    this.OrdersService
      .updateOrder(id, order)
      .subscribe({

        // ==========================
        // UPDATE RÉUSSI
        // ==========================

        next: (response: unknown) => {

          console.log(
            'Order updated successfully:',
            response
          );

          // Chercher l'index de la commande
          const index = this.orders.findIndex(
            o => o.id === id
          );

          // Si la commande existe
          if (index !== -1) {

            // Remplacer l'ancienne commande
            this.orders[index] = {
              ...order
            };
          }

          // Fermer le formulaire
          this.editMode = false;

          // Vider la commande sélectionnée
          this.selectedOrder = null;

          // Actualiser l'affichage
          this.cdr.detectChanges();
        },

        // ==========================
        // ERREUR
        // ==========================

        error: (error: unknown) => {

          console.log(
            'Erreur modification:',
            error
          );

        }

      });
  }


  // ==========================================
  // CONFIRMER LA RÉCEPTION
  // ==========================================

  confirmOrder(orderId: number): void {

    this.OrdersService
      .confirmOrder(orderId)
      .subscribe({

        next: (response: unknown) => {

          console.log(
            'Commande confirmée :',
            response
          );

          // Recharger les commandes
          this.loadOrders();
        },

        error: (error: unknown) => {

          console.log(
            'Erreur lors de la confirmation :',
            error
          );

        }

      });
  }


  // ==========================================
  // LOGOUT
  // ==========================================

  logout(): void {

    console.log(
      'LOGOUT CLICKED'
    );

    // Supprimer le token
    localStorage.removeItem('token');

    // Retour au login
    this.router.navigate([
      '/login'
    ]);
  }


  // ==========================================
  // ÉVALUER LE LIVREUR
  // ==========================================

  evaluerLivreur(order: any): void {

    // Sélectionner la commande
    this.selectedOrder = order;

    // Note par défaut
    this.evaluationNote = 5;

    // Vider le commentaire
    this.evaluationCommentaire = '';

    console.log(
      'Commande à évaluer :',
      this.selectedOrder
    );
  }


  // ==========================================
  // ENVOYER ÉVALUATION
  // ==========================================

  envoyerEvaluation(): void {

    // Vérifier qu'une commande est sélectionnée
    if (!this.selectedOrder) {
      return;
    }

    this.OrdersService
      .evaluateOrder(
        this.selectedOrder.id,
        this.evaluationNote,
        this.evaluationCommentaire
      )
      .subscribe({

        // ==========================
        // SUCCÈS
        // ==========================

        next: (response) => {

          console.log(
            'Évaluation enregistrée :',
            response
          );

          // Ajouter l'id à la liste
          this.evaluatedOrders.push(
            this.selectedOrder.id
          );

          // Sauvegarder dans localStorage
          localStorage.setItem(
            'evaluatedOrders',
            JSON.stringify(
              this.evaluatedOrders
            )
          );

          alert(
            'Évaluation envoyée avec succès ⭐'
          );

          // Fermer le formulaire
          this.selectedOrder = null;

          // Réinitialiser
          this.evaluationNote = 5;

          this.evaluationCommentaire = '';

          // Recharger les commandes
          this.loadOrders();
        },

        // ==========================
        // ERREUR
        // ==========================

        error: (error) => {

          console.log(
            'Erreur évaluation :',
            error
          );

          if (error.status === 409) {

            alert(
              error.error?.error ||
              'Cette commande a déjà été évaluée.'
            );

          } else {

            alert(
              "Erreur lors de l'envoi de l'évaluation"
            );
          }
        }

      });
  }
getOrderHistory(orderId: number): Observable<any[]> {
  return this.OrdersService.getOrderHistory(orderId);
}
  // ==========================================
  // ANNULER ÉVALUATION
  // ==========================================

  annulerEvaluation(): void {

    // Fermer le formulaire
    this.selectedOrder = null;

    // Réinitialiser la note
    this.evaluationNote = 5;

    // Réinitialiser le commentaire
    this.evaluationCommentaire = '';
  }


  // ==========================================
  // ANNULER MODIFICATION
  // ==========================================

  cancelEdit(): void {

    // Fermer le formulaire
    this.editMode = false;

    // Vider la commande sélectionnée
    this.selectedOrder = null;

    console.log(
      'Modification annulée'
    );
  }


  // ==========================================
  // PAIEMENT LIVRAISON
  // ==========================================

  payerLivraison(order: any, paymentMethod: string = 'CASH'): void {

  console.log('Commande à payer :', order);
  console.log('Order ID :', order.id);
  console.log('Méthode :', paymentMethod);

  this.paymentService
    .createPayment(order.id, paymentMethod)
    .subscribe({
      next: (response) => {

        console.log('Paiement effectué :', response);
  order.paid = true;

        alert(
          `Paiement effectué avec succès !\n` +
          `Frais de livraison : ${response.amount} DT`
        );

        this.loadOrders();
      },

      error: (error) => {

        console.log('Erreur paiement :', error);

        if (error.status === 409) {
          alert('Cette commande possède déjà un paiement.');
        } else {
          alert('Erreur lors du paiement.');
        }
      }
    });
}

}