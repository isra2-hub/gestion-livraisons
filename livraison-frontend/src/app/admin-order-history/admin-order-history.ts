import {
  ChangeDetectorRef,
  Component,
  Inject,
  OnInit,
  PLATFORM_ID
} from '@angular/core';

import {
  CommonModule,
  isPlatformBrowser
} from '@angular/common';

import {
  ActivatedRoute,
  RouterLink
} from '@angular/router';

import { OrdersService } from '../services/orders.service';

@Component({
  selector: 'app-admin-order-history',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './admin-order-history.html',
  styleUrl: './admin-order-history.css'
})
export class AdminOrderHistory implements OnInit {

  // ID de la commande
  orderId!: number;

  // Historique des statuts
  history: any[] = [];

  // Message d'erreur
  message = '';

  constructor(
    private route: ActivatedRoute,
    private ordersService: OrdersService,
    private cdr: ChangeDetectorRef,

    // Pour éviter les appels API pendant le SSR
    @Inject(PLATFORM_ID)
    private platformId: Object
  ) {}

  ngOnInit(): void {

    if (isPlatformBrowser(this.platformId)) {

      this.loadHistory();

    }

  }

  loadHistory(): void {

    // Récupérer l'id depuis l'URL
    const id = this.route.snapshot.paramMap.get('id');

    this.orderId = Number(id);

    console.log(
      'ID COMMANDE :',
      this.orderId
    );

    // Vérifier l'id
    if (!this.orderId) {

      this.message =
        'Identifiant de commande invalide.';

      return;
    }

    // Appeler le backend
    this.ordersService
      .getOrderHistory(this.orderId)
      .subscribe({

        next: (data) => {

          console.log(
            'HISTORIQUE REÇU :',
            data
          );

          this.history = data;

          this.cdr.detectChanges();

        },

        error: (error) => {

          console.log(
            'ERREUR HISTORIQUE :',
            error
          );

          this.message =
            'Impossible de récupérer l’historique de la commande.';

          this.cdr.detectChanges();

        }

      });

  }

}

